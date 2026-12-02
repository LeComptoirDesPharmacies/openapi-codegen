# OpenAPI Generator for the python-rest-client-codegen library

## Overview
This is a boiler-plate project to generate your own project derived from an OpenAPI specification.

## httpx library (LDS-5451)

The generator supports two HTTP libraries:

- **urllib3** (default) — unchanged, used by all existing services.
- **httpx** (opt-in) — `generate_consumer(spec, out_dir, library="httpx")` or `--library httpx`.
  The generator then automatically enables `supportHttpxSync`: every operation exposes a
  synchronous `*_sync` variant in addition to the `async` version.

**Why httpx?** Envoy sidecars close idle connections (1 h timeout); urllib3 reuses those
dead connections → `ConnectionResetError [104]` (LDS-5451). httpx expires its keepalive
connections after **5 s of inactivity by default** (`httpx.Limits.keepalive_expiry`), which
makes the problem structurally impossible.

The stock httpx `rest.mustache` is used **unmodified** (no local fork). Note that unlike
urllib3, httpx does not retry connection-establishment errors by default: transient
connection failures are currently not retried on httpx clients. Restoring this (a
`retries` option on the generated transport) is planned as an upstream contribution,
following [#23032](https://github.com/OpenAPITools/openapi-generator/issues/23032)/[#24128](https://github.com/OpenAPITools/openapi-generator/pull/24128).

⚠️ httpx limitations: `Configuration(retries=...)` (urllib3.Retry) is **ignored** by the
httpx client — clients that depend on a retry policy (e.g. SmartRetry) must stay on urllib3.

## openapi-generator 7.8.0 → 7.24.0 bump notes

**Stock** behavior changes shipped with the bump (to be checked by each service when it
bumps its `python-rest-client-codegen` dependency):

1. **Multi/csv query params are now encoded**: `parameters_to_url_query` applies `quote()`
   to values (`ids=a b` → `ids=a%20b`). Check for double-encoding downstream.
   LCDP delta on top: parameter **names** are quoted too (`o[eq]` → `o%5Beq%5D`).
   Stock 7.24 leaves them raw, which is invalid per RFC 3986; urllib3 silently re-encodes
   them on the wire but httpx sends them as-is, and the api-gateway then re-encodes the
   whole query, double-encoding already-quoted values (staging 400 on `orderBy`, LDS-5451).
2. **`text/*` responses returned as data**: 7.8 raised `ApiException` for anything other
   than `text/plain`; 7.24 returns any `text/*` as a string. Error handlers that relied on
   the exception (e.g. gateway HTML error pages) must be checked.
3. **`Cookie` header reformatted** for cookie auth (`key="value"` instead of the raw value).
4. The historical `model.mustache` override (ISO8601 ms `json_encoders`) has been removed:
   pydantic v2 no longer consults `json_encoders`. The milliseconds convention is still
   guaranteed on request bodies by `api_client.sanitize_for_serialization`.
5. **Consumers must upgrade to `pydantic >= 2.11`** (required by the 7.24 generated
   client; the wheel's `install_requires` now enforces it).

## openapi-generator 7.25.0 → 7.26.0 bump notes

The `lcdp/api.mustache` and `lcdp/api_client.mustache` overrides were rebased on 7.26.0:

1. **Query parameter names are quoted upstream**, so the LCDP override that quoted them
   (`o[eq]` → `o%5Beq%5D`) is gone; keeping it would have encoded them twice.
2. **Exploded object query parameters** (`style: form, explode: true` on a map or a model) are
   sent as one parameter per entry, through the new `ApiClient.explode_query_object`.
3. **JSON header parameters** (`content: application/json` on a header) are serialized with
   `json.dumps`.

## openapi-generator 7.24.0 → 7.25.0 bump notes

**Stock** behavior changes shipped with the bump (to be checked by each service when it
bumps its `python-rest-client-codegen` dependency):

1. **API imports are now fully qualified**: `apiPackage` carries the whole package
   (`gen.client.controllers`, not `controllers`), which fixes the unusable
   `from controllers.pets_api import PetsApi` in the generated tests (LDS-6104). The LCDP
   `api_client_utils.mustache` override no longer prefixes it with `packageName`.
2. **`None` entries are kept when serializing lists**: `to_dict()` emits
   `x.to_dict() if x is not None else None` instead of skipping the empty ones, so a list
   with holes keeps its length. Code relying on the old compaction must be checked.
3. **New `proxy_ssl_context` on `Configuration`**: TLS context for the handshake with the
   proxy itself, independent of the destination TLS settings. A proxy picked up from the
   environment is now re-resolved when `host` is assigned.
4. **The jar now comes from the upstream `openapi-generator-cli` package**: the wheel used to
   embed the jar shipped by `python-openapi-generator-cli-jar`, which is only published on
   PyPI up to 7.24.0 (it lags releases by months). `openapi-generator-cli` is the package the
   OpenAPI Generator team publishes for every release, so the bump no longer waits on a third
   party. It ships the jar as `openapi-generator.jar`; `setup.py` copies it under the
   historical `openapi-generator-cli.jar` name, so `ghost_package/codegen.py` and consumers
   are unchanged. It requires **Python >= 3.10** to build the wheel, where the old package
   declared no `requires-python` at all. This constrains the build environment only, not the
   published package, whose `install_requires` is still just `pydantic`. The CI image ships
   Python 3.12, and the wheel build was verified on it.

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
|----- fr.lcdp.codegen.PythonRestClientCodegen.java // generator file
|---- resources
|----- python.lcdp // template files
```


Templates in this folder:

`src/main/resources/python/lcdp`

Once modified, you can run this:

```
mvn package
```

In your generator project. A single jar file will be produced in `target`. You can now use that with [OpenAPI Generator](https://openapi-generator.tech):

For mac/linux:
```
java -cp /path/to/openapi-generator-cli.jar:/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g python-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```
(Do not forget to replace the values `/path/to/openapi-generator-cli.jar`, `/path/to/your.jar` and `/path/to/openapi.yaml` in the previous command)

For Windows users, you will need to use `;` instead of `:` in the classpath, e.g.
```
java -cp /path/to/openapi-generator-cli.jar;/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g python-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```

Now your templates are available to the client generator and you can write output values

## Debugging

You can execute the `java` command from above while passing different debug flags to show
the object you have available during client generation:

```
# The following additional debug options are available for all codegen targets:
# -DdebugOpenAPI prints the OpenAPI Specification as interpreted by the codegen
# -DdebugModels prints models passed to the template engine
# -DdebugOperations prints operations passed to the template engine
# -DdebugSupportingFiles prints additional data passed to the template engine

java -DdebugOperations -cp /path/to/openapi-generator-cli.jar:/path/to/your.jar org.openapitools.codegen.OpenAPIGenerator generate -g python-rest-client-codegen -i /path/to/openapi.yaml -o ./test
```

Will, for example, output the debug info for operations.
You can use this info in the `api.mustache` file.
