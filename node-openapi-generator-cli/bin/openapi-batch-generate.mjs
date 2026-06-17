#!/usr/bin/env node
/**
 * openapi-batch-generate — config-driven batch runner for openapi-generator-cli.
 *
 * Generic engine: discovers every spec in a directory and generates a client
 * for each one in a SINGLE JVM batch (the codegen's `batch` command processes
 * all configs with internal multithreading, paying the ~5s JVM startup once
 * instead of per-resource). Caches on a set of package versions so repeat
 * installs are a no-op.
 *
 * NOTHING in here is project-specific: the input spec, the generator, the
 * optional custom JAR, the output layout and the cache key all come from a
 * JSON config provided by the consumer package. See README.md for the schema.
 *
 * Usage (from a consumer package, cwd = that package):
 *   openapi-batch-generate --config internals/codegen.config.json
 *   openapi-batch-generate --config internals/codegen.config.json --force
 *   openapi-batch-generate --config internals/codegen.config.json --clean
 *   openapi-batch-generate --config <path> --cwd <dir>   # override consumer dir
 */
import { execSync } from 'node:child_process';
import {
  existsSync,
  mkdirSync,
  mkdtempSync,
  readdirSync,
  readFileSync,
  rmSync,
  writeFileSync,
} from 'node:fs';
import { createRequire } from 'node:module';
import { tmpdir } from 'node:os';
import { dirname, isAbsolute, join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

const BIN_DIR = dirname(fileURLToPath(import.meta.url));
const WRAPPER_DIR = resolve(BIN_DIR, '..');

// ---------------------------------------------------------------------------
// CLI args
// ---------------------------------------------------------------------------
function parseArgs(argv) {
  const out = { force: false, clean: false, config: null, cwd: null };
  for (let i = 0; i < argv.length; i++) {
    const a = argv[i];
    if (a === '--force') out.force = true;
    else if (a === '--clean') out.clean = true;
    else if (a === '--config') out.config = argv[++i];
    else if (a.startsWith('--config=')) out.config = a.slice('--config='.length);
    else if (a === '--cwd') out.cwd = argv[++i];
    else if (a.startsWith('--cwd=')) out.cwd = a.slice('--cwd='.length);
    else throw new Error(`Unknown argument: ${a}`);
  }
  return out;
}

const cli = parseArgs(process.argv.slice(2));

// The consumer package directory. During a `postinstall`/`generate` script,
// the package manager runs us with cwd = the package's own directory, so
// process.cwd() is the right default. --cwd overrides for manual runs.
const CONSUMER_DIR = resolve(cli.cwd || process.cwd());

if (!cli.config) {
  console.error(
    'openapi-batch-generate: missing --config <path> (relative to the consumer package).',
  );
  process.exit(2);
}
const CONFIG_FILE = resolve(CONSUMER_DIR, cli.config);
if (!existsSync(CONFIG_FILE)) {
  console.error(`openapi-batch-generate: config not found at ${CONFIG_FILE}`);
  process.exit(2);
}

const config = JSON.parse(readFileSync(CONFIG_FILE, 'utf8'));
const LABEL = config.label || 'openapi-batch';
function log(msg) {
  console.log(`[${LABEL}] ${msg}`);
}

// ---------------------------------------------------------------------------
// Config with defaults
// ---------------------------------------------------------------------------
const SPEC_EXTENSION = config.specExtension || '.yaml';
const SKIP_SPECS = new Set(config.skipSpecs || []);
const OUTPUT_DIR = resolve(CONSUMER_DIR, config.outputDir || 'gen');
const VERSION_FILE = resolve(
  CONSUMER_DIR,
  config.versionFile || '.codegen-version',
);
const CACHE_KEY_PACKAGES = config.cacheKeyPackages || [];
const ENTRY_FILE = config.entryFile || null; // e.g. "index.ts"; null → dir non-empty
const PACKAGE_JSON_FILE = join(CONSUMER_DIR, 'package.json');

function required(name, value) {
  if (!value) {
    throw new Error(`openapi-batch-generate: config field "${name}" is required`);
  }
  return value;
}

const GENERATOR_NAME = required('generatorName', config.generatorName);

// ---------------------------------------------------------------------------
// Resolution helpers
// ---------------------------------------------------------------------------
function findUpwards(startDir, relativePath) {
  let current = startDir;
  while (true) {
    const candidate = join(current, relativePath);
    if (existsSync(candidate)) return candidate;
    const parent = dirname(current);
    if (parent === current) return null;
    current = parent;
  }
}

// A path that may be a direct (absolute/relative) path on disk, or a reference
// into node_modules (e.g. "@lcdp/api/rest"). Tries on-disk first, then walks up
// node_modules from the consumer dir.
function resolveModuleOrPath(value, label) {
  const direct = resolve(CONSUMER_DIR, value);
  if (existsSync(direct)) return direct;
  const fromModules = findUpwards(
    CONSUMER_DIR,
    join('node_modules', ...value.split('/')),
  );
  if (fromModules) return fromModules;
  throw new Error(
    `openapi-batch-generate: cannot resolve ${label} "${value}" ` +
      `(looked on disk relative to ${CONSUMER_DIR} and in node_modules upwards).`,
  );
}

// The upstream CLI ships alongside THIS wrapper — resolve it relative to us,
// no need to walk the consumer's tree.
function findCliMain() {
  const requireFromWrapper = createRequire(`${WRAPPER_DIR}/`);
  return requireFromWrapper.resolve(
    '@openapitools/openapi-generator-cli/main.js',
  );
}

function resolveOpenapitools() {
  if (config.openapitools) return resolve(CONSUMER_DIR, config.openapitools);
  const local = join(CONSUMER_DIR, 'openapitools.json');
  if (existsSync(local)) return local;
  // Fall back to the version bundled with this wrapper.
  return join(WRAPPER_DIR, 'conf', 'openapitools.json');
}

function quote(s) {
  return process.platform === 'win32' ? `"${s}"` : JSON.stringify(s);
}

// ---------------------------------------------------------------------------
// Cache key
// ---------------------------------------------------------------------------
function serializeCodegenVersions() {
  if (CACHE_KEY_PACKAGES.length === 0) return null;
  const pkg = JSON.parse(readFileSync(PACKAGE_JSON_FILE, 'utf8'));
  return CACHE_KEY_PACKAGES.map((name) => {
    const version =
      pkg.devDependencies?.[name] ?? pkg.dependencies?.[name] ?? null;
    if (!version) {
      throw new Error(
        `openapi-batch-generate: cacheKeyPackage "${name}" not found in ` +
          `dependencies/devDependencies of ${PACKAGE_JSON_FILE}`,
      );
    }
    return `${name}@${version}`;
  }).join('\n');
}

function readGeneratedVersions() {
  if (!existsSync(VERSION_FILE)) return null;
  return readFileSync(VERSION_FILE, 'utf8').trim();
}

function writeGeneratedVersions(serialized) {
  if (serialized == null) return;
  writeFileSync(VERSION_FILE, `${serialized}\n`, 'utf8');
}

// ---------------------------------------------------------------------------
// Output management
// ---------------------------------------------------------------------------
function cleanGeneratedResources() {
  if (existsSync(OUTPUT_DIR)) {
    log(`Removing ${config.outputDir || 'gen'}/`);
    rmSync(OUTPUT_DIR, { recursive: true, force: true });
  }
  if (existsSync(VERSION_FILE)) rmSync(VERSION_FILE);
}

function discoverResources(specsDir) {
  return readdirSync(specsDir)
    .filter((f) => f.endsWith(SPEC_EXTENSION) && !SKIP_SPECS.has(f))
    .map((f) => f.slice(0, -SPEC_EXTENSION.length))
    .sort();
}

// Renders a flat object as YAML key/value pairs at one indent level.
// Sufficient here — additionalProperties are strings/numbers/booleans.
function yamlEntries(obj, indent = '') {
  return Object.entries(obj)
    .map(
      ([k, v]) =>
        `${indent}${k}: ${typeof v === 'string' ? v : JSON.stringify(v)}`,
    )
    .join('\n');
}

function writeBatchConfig(path, { inputSpec, outputDir, additionalProperties }) {
  const lines = [
    `inputSpec: ${inputSpec}`,
    `generatorName: ${GENERATOR_NAME}`,
    `outputDir: ${outputDir}`,
  ];
  if (additionalProperties && Object.keys(additionalProperties).length > 0) {
    lines.push('additionalProperties:', yamlEntries(additionalProperties, '  '));
  }
  writeFileSync(path, lines.join('\n'), 'utf8');
}

function resourceGenerated(resource) {
  const dir = join(OUTPUT_DIR, resource);
  if (!existsSync(dir)) return false;
  if (ENTRY_FILE) return existsSync(join(dir, ENTRY_FILE));
  return readdirSync(dir).length > 0;
}

// ---------------------------------------------------------------------------
// Main
// ---------------------------------------------------------------------------
if (cli.clean) {
  cleanGeneratedResources();
  process.exit(0);
}

const currentVersions = serializeCodegenVersions();
const generatedVersions = readGeneratedVersions();

if (
  !cli.force &&
  currentVersions != null &&
  generatedVersions === currentVersions
) {
  log('Already generated for current codegen versions, skipping.');
  process.exit(0);
}

const specsDir = resolveModuleOrPath(
  required('specDir', config.specDir),
  'specDir',
);

const customJar = config.customJar
  ? resolveModuleOrPath(config.customJar, 'customJar')
  : null;

const openapitools = resolveOpenapitools();
const cliMain = findCliMain();
const resources = discoverResources(specsDir);

if (resources.length === 0) {
  throw new Error(
    `openapi-batch-generate: no "${SPEC_EXTENSION}" specs found in ${specsDir}`,
  );
}

log(`Generating ${resources.length} resource(s) with "${GENERATOR_NAME}"...`);

cleanGeneratedResources();
mkdirSync(OUTPUT_DIR, { recursive: true });

const batchDir = mkdtempSync(join(tmpdir(), 'openapi-batch-'));
const batchFiles = [];
for (const resource of resources) {
  const cfgPath = join(batchDir, `${resource}.yaml`);
  writeBatchConfig(cfgPath, {
    inputSpec: join(specsDir, `${resource}${SPEC_EXTENSION}`),
    outputDir: join(OUTPUT_DIR, resource),
    additionalProperties: config.additionalProperties || {},
  });
  batchFiles.push(cfgPath);
}

log(`Running codegen batch (${batchFiles.length} resources, single JVM)...`);
const batchCmd = [
  quote(process.execPath),
  quote(cliMain),
  '--openapitools',
  quote(openapitools),
  ...(customJar ? ['--custom-generator', quote(customJar)] : []),
  'batch',
  ...batchFiles.map(quote),
].join(' ');

try {
  execSync(batchCmd, { cwd: CONSUMER_DIR, stdio: 'inherit' });
} finally {
  rmSync(batchDir, { recursive: true, force: true });
}

const generated = resources.filter(resourceGenerated);
if (generated.length === 0) {
  throw new Error('openapi-batch-generate: no resources were generated.');
}
if (generated.length < resources.length) {
  const missing = resources.filter((r) => !generated.includes(r));
  console.warn(
    `[${LABEL}] WARN: ${missing.length} resource(s) failed: ${missing.join(', ')}`,
  );
}

writeGeneratedVersions(currentVersions);
log(`Generation complete (${generated.length} resource(s)).`);
