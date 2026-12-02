# OpenAPI Generator for the react-rest-client-codegen library

## Overview
This is a boiler-plate project to generate your own project derived from an OpenAPI specification.
Its goal is to get you started with the basic plumbing so you can put in your own logic.
It won't work without your changes applied.

## openapi-generator 7.25.0 → 7.26.0 bump notes

The `runtime.mustache` override is gone: upstream 7.26.0 names downloaded files itself
(#24957, #24974). Only `apis.mustache` remains overridden, rebased on 7.26.0, for the
content-type dispatch of the responses.

* **download**: `BlobApiResponse.value()` returns a `runtime.HttpFile` (`Blob & { readonly
  name: string }`) named from `Content-Disposition` (RFC 6266, `filename*` first). In a
  browser it is a real `File`. File responses are now typed `runtime.HttpFile` instead of
  `File`: code that hands a download to something typed `File` must take a `Blob` with a
  `name` instead (or `runtime.HttpFile`). `FileApiResponse` no longer exists.
* **upload**: file parameters stay typed `File`, unchanged.
* Exploded `form` query parameters on a map or a free-form object are sent one entry per
  parameter, skipping `null` values; `deepObject` parameters are left to the runtime.

## openapi-generator 7.8.0 → 7.25.0 bump notes

The four template overrides were rebased on upstream 7.25.0. Behaviour changes to check when
a consumer bumps `@lcdp/react-rest-client-codegen`:

1. **`format: date` round-trips on the local calendar (LDS-6054)**. The local
   `toDateISOString` override is gone; the upstream `serializeDate` / `parseDate` helpers now
   handle both directions on the **local** calendar, so a date no longer shifts by a day.
   Before, serialization was local but parsing was UTC, and the round-trip could lose a day
   west of UTC. `format: date-time` still uses UTC — it is a real instant. The
   `dateLibrary` option (`date`, the default, or `string` to opt out entirely) selects this.
2. **Optional properties follow the spec's `nullable` again**. Upstream 7.25 distinguishes
   the cases: an optional **nullable** property keeps `null` as `null` and `undefined` as
   `undefined`; an optional **non-nullable** one that comes back `null` is normalized to
   `undefined`. Our override used to preserve the raw value in every case, so code that
   tested a non-nullable optional field for `null` must be checked.
3. **`models.mustache` and `modelGeneric.mustache` overrides were dropped** — upstream now
   does exactly what they did. Only `apis.mustache` and `runtime.mustache` remain overridden.
4. **The per-call `try/catch` that logged to `console.debug` is gone.** Errors still surface
   as the raw `Response` (the runtime throws it as is), only the debug logging disappeared.
5. **Two new outputs**: a `docs/` folder and `tsconfig.esm.json` (upstream now ships an ESM
   build alongside the CommonJS one).
6. Operations exposing several content-types can be generated as one typed overload per
   content-type with `--global-property splitOperationsByContentType=true` (off by default,
   so nothing changes unless a consumer opts in).

### Files are the DOM `File`, not a bespoke `BlobWithMeta`

A file parameter or response used to be typed `runtime.BlobWithMeta` (`{ blob, filename }`),
a local type invented to carry the filename that a bare `Blob` drops. It is now the standard
DOM `File`, which extends `Blob` and carries its `name`:

* **upload**: `FormData.append(name, file)` emits the right `filename` on its own, so the
  `apisFormParams.mustache` override is gone and the upstream partial is used as is;
* **download**: `FileApiResponse` hands back `new File([blob], <Content-Disposition name>)`,
  so the filename the standard API drops is still there;
* `BlobWithMeta` and `instanceOfBlobWithMeta` are gone from `runtime.ts`.

Consumer migration: `.blob` becomes the `File` itself and `.filename` becomes `.name`. Code
that built the wrapper by hand (`files.map(f => ({ blob: f, filename: f.name }))`) just
passes the files straight through.

### Two behaviours moved back to the consumer

The overrides used to carry two things the upstream templates leave alone. Both are gone, so
a consumer has to provide them itself:

1. **Return types no longer carry `| File`.** The overrides added it to every non-file
   response, because the content-type dispatch can fall back to a file when the server
   answers something other than JSON — which forced consumers into type gymnastics to strip it
   back out. The dispatch now casts, exactly as it already did for `TextApiResponse`, so a JSON
   operation is typed as its JSON payload. An operation the spec declares as a file is still
   typed `File`.
2. **The runtime no longer forces network defaults.** It used to return `'omit'` for
   `credentials` and `'origin'` for `referrerPolicy` (a parameter added on top of the upstream
   `ConfigurationParameters`). Both are back to fetch's own defaults; pass them through the
   upstream `fetchApi` option instead:

```ts
new Configuration({
  fetchApi: (input: RequestInfo | URL, init?: RequestInit) =>
    fetch(input, { ...init, credentials: 'omit', referrerPolicy: 'origin' }),
});
```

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