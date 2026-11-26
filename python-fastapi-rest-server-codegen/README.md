# OpenAPI Generator for the python-fastapi-rest-server-codegen library

## Overview
This is a boiler-plate project to generate your own project derived from an OpenAPI specification.

## openapi-generator 7.25.0 -> 7.26.0 bump notes

The two LCDP shims of the 7.25 bump are gone, their fixes being upstream in 7.26.0:

1. **Path, query, header and cookie parameters are coercible again** (upstream #24793, issue
   #21905): `productId: Annotated[int, Field(description=...)] = Path(...)`, so `?p=12` is
   accepted again without the local `x-py-typing` override. Body parameters keep the strict
   typing of point 1 below.
2. **`useExternalImplementationPackage` is an upstream option** (upstream #24955): with it,
   `fastapiImplementationPackage` is imported as-is and its `__init__.py` is not generated.
   `ghost_package/codegen.py` passes it unchanged.
3. `extra_models.TokenModel` is only imported by APIs that declare a security scheme.

## openapi-generator 7.8.0 -> 7.25.0 bump notes

**Stock** behaviour changes shipped with the bump (to be checked by each service when it
bumps its `python-fastapi-rest-server-codegen` dependency):

1. **Endpoint parameters are strictly typed.** A path or query parameter used to be
   `productId: int = Path(...)`; it is now
   `productId: Annotated[StrictInt, Field(description=...)] = Path(...)`, and numeric
   constraints travel as `Annotated[int, Field(strict=True, ge=0)]`. Values that used to be
   coerced loosely are now validated strictly — worth an integration check on each endpoint.
2. **A required non-path parameter is finally marked required.** Upstream keyed the default
   off `isPathParam`, so a required header, query or form parameter defaulted to `None`; it
   now uses `required`, hence `...`.
3. **File form parameters use `File(...)` instead of `Form(...)`**, and form parameters carry
   an `alias`.
4. **`pattern` moved to the `x-regex` vendor extension**, and `examples` are emitted from
   `x-py-example` / `x-py-fastapi-example`.
5. **The response keyed `default` in the spec** is now rendered as `"default"` instead of an
   invalid status code, and the path is no longer HTML-escaped (`{{{path}}}`).

The LCDP overrides kept on top: the `context`/`health`/`token` templates (LCDP-only), the
enum default value on endpoint arguments, the `security_api` and `model_oneof` overrides
(unchanged upstream between 7.8.0 and 7.25.0), and the ISO8601-milliseconds `json_encoders`
in `model_generic`.

> The `json_encoders` override is most likely dead weight: pydantic v2 no longer consults it,
> which is why the same override was dropped from `python-rest-client-codegen` during its own
> bump. It is kept here so this bump does not change date serialization; removing it deserves
> its own change, verified against a consumer.

The jar embedded in the wheel now comes from the upstream `openapi-generator-cli` package
rather than `python-openapi-generator-cli-jar`, which is not published beyond 7.24.0. It ships
the jar as `openapi-generator.jar`; `setup.py` copies it under the historical
`openapi-generator-cli.jar` name, so `ghost_package/codegen.py` and consumers are unchanged.
Building the wheel requires **Python >= 3.10**.

## What's OpenAPI
The goal of OpenAPI is to define a standard, language-agnostic interface to REST APIs which allows both humans and computers to discover and understand the capabilities of the service without access to source code, documentation, or through network traffic inspection.
When properly described with OpenAPI, a consumer can understand and interact with the remote service with a minimal amount of implementation logic.
Similar to what interfaces have done for lower-level programming, OpenAPI removes the guesswork in calling the service.

Check out [OpenAPI-Spec](https://github.com/OAI/OpenAPI-Specification) for additional information about the OpenAPI project, including additional libraries with support for other languages and more. 

## How do I use this?
At this point, you've likely generated a server setup.  It will include something along these lines:

```
.
|- README.md    // this file
|- pom.xml      // build script
|-- src
|--- main
|---- java
|----- fr.lcdp.codegen.PythonRestServerCodegen.java // generator file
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

Now your templates are available to the server generator and you can write output values

## Debugging

You can execute the `java` command from above while passing different debug flags to show
the object you have available during server generation:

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