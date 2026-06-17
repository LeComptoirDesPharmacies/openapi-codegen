# @lcdp/node-openapi-generator-cli

An npm wrapper around [OpenAPITools/openapi-generator](https://github.com/OpenAPITools/openapi-generator).

It exposes two bins:

- **`openapi-generator-cli`** — the upstream CLI, re-exported as-is.
- **`openapi-batch-generate`** — a config-driven batch runner (below).

## `openapi-batch-generate`

A generic engine to generate a client for **every spec in a directory** in a
**single JVM batch** (paying the ~5s JVM startup once instead of per-resource),
with a version-based cache so repeat installs are a no-op.

Nothing here is project-specific: the input specs, the generator, the optional
custom JAR, the output layout and the cache key all come from a JSON config that
the **consumer** package provides. Run it from the consumer package (a
`postinstall`/`generate` script), where the package manager sets the cwd to that
package's own directory:

```jsonc
// package.json of the consumer (e.g. lcdp-api-client)
{
  "scripts": {
    "postinstall": "openapi-batch-generate --config internals/codegen.config.json",
    "generate":    "openapi-batch-generate --config internals/codegen.config.json --force",
    "clean":       "openapi-batch-generate --config internals/codegen.config.json --clean"
  },
  "devDependencies": {
    "@lcdp/node-openapi-generator-cli": "^1.11.0"
  }
}
```

### Flags

| Flag | Effect |
| --- | --- |
| `--config <path>` | **Required.** Path to the JSON config, relative to the consumer dir. |
| `--force` | Ignore the version cache and regenerate. |
| `--clean` | Remove the output dir and the version file, then exit. |
| `--cwd <dir>` | Override the consumer dir (defaults to `process.cwd()`). |

### Config schema

```jsonc
{
  "label": "lcdp-api-client",            // optional, used in log lines
  "specDir": "@lcdp/api/rest",           // dir of specs: on-disk path, or a
                                         //   node_modules subpath resolved upwards
  "specExtension": ".yaml",              // optional, default ".yaml"
  "skipSpecs": ["common.yaml"],          // optional, filenames to ignore
  "generatorName": "react-rest-client",  // required, the openapi generator name
  "customJar": "@lcdp/react-rest-client-codegen/target/react-rest-client-codegen.jar",
                                         // optional, custom generator JAR
                                         //   (on-disk or node_modules subpath)
  "outputDir": "gen",                    // optional, default "gen" (relative to consumer)
  "entryFile": "index.ts",               // optional; if set, a resource counts as
                                         //   generated only when this file exists
  "additionalProperties": {              // optional, passed to the generator
    "snapshot": false,
    "supportsES6": true,
    "modelPropertyNaming": "original",
    "typescriptThreePlus": true
  },
  "cacheKeyPackages": [                  // optional; versions read from the consumer's
    "@lcdp/api",                         //   package.json (dev)dependencies form the
    "@lcdp/node-openapi-generator-cli",  //   cache key written to .codegen-version.
    "@lcdp/react-rest-client-codegen"    //   Omit to disable caching.
  ],
  "versionFile": ".codegen-version",     // optional, default ".codegen-version"
  "openapitools": "openapitools.json"    // optional; defaults to <consumer>/openapitools.json,
                                         //   else the openapitools.json bundled with this wrapper
}
```

### Requirements

- **Java** must be on `PATH`. The version must satisfy the custom generator JAR
  (e.g. `@lcdp/react-rest-client-codegen` is compiled for **Java 21**).

---

# OpenAPI Generator for the react-rest-client-codegen library

## Overview
This is a boiler-plate project to generate your own project derived from an OpenAPI specification.
Its goal is to get you started with the basic plumbing so you can put in your own logic.
It won't work without your changes applied.

## What's OpenAPI
The goal of OpenAPI is to define a standard, language-agnostic interface to REST APIs which allows both humans and computers to discover and understand the capabilities of the service without access to source code, documentation, or through network traffic inspection.
When properly described with OpenAPI, a consumer can understand and interact with the remote service with a minimal amount of implementation logic.
Similar to what interfaces have done for lower-level programming, OpenAPI removes the guesswork in calling the service.

Check out [OpenAPI-Spec](https://github.com/OAI/OpenAPI-Specification) for additional information about the OpenAPI project, including additional libraries with support for other languages and more. 

## How do I use this?
At this point, you've likely generated a client setup.  It will include something along these lines:

```
.
|- README.md    // this file
|- pom.xml      // build script
|-- src
|--- main
|---- java
|----- fr.lecomptoirdespharmacies.codegen.ReactRestClientCodegen.java // generator file
|---- resources
|----- react-rest-client-codegen // template files
|----- META-INF
|------ services
|------- org.openapitools.codegen.CodegenConfig
```

You _will_ need to make changes in at least the following:

`ReactRestClientCodegenGenerator.java`

Templates in this folder:

`src/main/resources/react-rest-client-codegen`

Once modified, you can run this:

```
mvn package
```

In your generator project. A single jar file will be produced in `target`. You can now use that with [OpenAPI Generator](https://openapi-generator.tech):

For mac/linux:
```
java -cp /path/to/openapi-generator-cli.jar:/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g react-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```
(Do not forget to replace the values `/path/to/openapi-generator-cli.jar`, `/path/to/your.jar` and `/path/to/openapi.yaml` in the previous command)

For Windows users, you will need to use `;` instead of `:` in the classpath, e.g.
```
java -cp /path/to/openapi-generator-cli.jar;/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g react-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```

Now your templates are available to the client generator and you can write output values

## But how do I modify this?
The `ReactRestClientCodegenGenerator.java` has comments in it--lots of comments.  There is no good substitute
for reading the code more, though.  See how the `ReactRestClientCodegenGenerator` implements `CodegenConfig`.
That class has the signature of all values that can be overridden.

For the templates themselves, you have a number of values available to you for generation.
You can execute the `java` command from above while passing different debug flags to show
the object you have available during client generation:

```
# The following additional debug options are available for all codegen targets:
# -DdebugOpenAPI prints the OpenAPI Specification as interpreted by the codegen
# -DdebugModels prints models passed to the template engine
# -DdebugOperations prints operations passed to the template engine
# -DdebugSupportingFiles prints additional data passed to the template engine

java -DdebugOperations -cp /path/to/openapi-generator-cli.jar:/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g react-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```

Will, for example, output the debug info for operations.
You can use this info in the `api.mustache` file.