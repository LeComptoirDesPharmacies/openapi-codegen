package fr.lcdp.codegen;

import org.openapitools.codegen.CliOption;
import org.openapitools.codegen.CodegenMediaType;
import org.openapitools.codegen.CodegenOperation;
import org.openapitools.codegen.CodegenParameter;
import org.openapitools.codegen.CodegenProperty;
import org.openapitools.codegen.CodegenResponse;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
import org.openapitools.codegen.languages.SpringCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.OperationMap;
import org.openapitools.codegen.model.OperationsMap;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import static org.openapitools.codegen.utils.StringUtils.camelize;
import static org.openapitools.codegen.utils.StringUtils.underscore;

public class SpringCloudFeignClientCodegen extends SpringCodegen {

  /**
   * When enabled, an operation whose request body and/or 2xx response expose several content-types
   * with <em>different</em> schemas (e.g. {@code application/json -> PaginatedOrders} and
   * {@code application/directlog -> string/binary}) is split into one method per content-type: each
   * variant carries a single {@code Content-Type}/{@code Accept} and a body/return type derived from
   * that media-type schema. Both the request and response axes are split (their cartesian product
   * when both are plural).
   */
  public static final String SPLIT_OPERATIONS_BY_CONTENT_TYPE = "splitOperationsByContentType";

  private boolean splitOperationsByContentType = false;

  public void setSplitOperationsByContentType(boolean splitOperationsByContentType) {
    this.splitOperationsByContentType = splitOperationsByContentType;
  }

  /**
   * Configures the type of generator.
   *
   * @return  the CodegenType for this generator
   * @see     org.openapitools.codegen.CodegenType
   */
  public CodegenType getTag() {
    return CodegenType.OTHER;
  }

  /**
   * Configures a friendly name for the generator.  This will be used by the generator
   * to select the library with the -g flag.
   *
   * @return the friendly name for the generator
   */
  public String getName() {
    return "spring-cloud-feign-client";
  }

  /**
   * Returns human-friendly help for the generator.  Provide the consumer with help
   * tips, parameters here
   *
   * @return A string value for the help message
   */
  public String getHelp() {
    return "Generates a spring-cloud server library.";
  }

  public SpringCloudFeignClientCodegen() {
    super();

    /**
     * Template Location.  This is the location which templates will be read from.  The generator
     * will use the resource stream to attempt to read the templates.
     */
    interfaceOnly = false;
    skipDefaultInterface = true;
    this.setLibrary("spring-cloud");
    this.setUseTags(true);

    cliOptions.add(CliOption.newBoolean(SPLIT_OPERATIONS_BY_CONTENT_TYPE,
        "Generate one method per request/response content-type when an operation exposes several content-types with different schemas.",
        splitOperationsByContentType));
  }

  @Override
  public void processOpts() {
    super.processOpts();

      // Since 7.x the pom can come from pom.mustache, pom-sb3.mustache or pom-sb4.mustache depending on the Spring Boot version
      supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().matches("pom(-sb[34])?\\.mustache"));
      supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().equals("README.mustache"));


    // Modify ClientConfiguration to load token from spring security context
    supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().equals("clientConfiguration.mustache"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/clientConfiguration.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "ClientConfiguration.java"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/authorizationToken.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "AuthorizationToken.java"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/dynamicApiKeyRequestInterceptor.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "DynamicApiKeyRequestInterceptor.java"));

    // Modify ApiClient
    this.apiTemplateFiles.remove("apiClient.mustache");
    this.apiTemplateFiles.put("custom-scfcc/apiClient.mustache", "Client.java");
    this.apiTemplateFiles.put("custom-scfcc/apiWithUriClient.mustache", "WithUriClient.java");

    // Modify Api
    this.apiTemplateFiles.put("custom-scfcc/apiWithUri.mustache", "WithUri.java");

    convertPropertyToBooleanAndWriteBack(SPLIT_OPERATIONS_BY_CONTENT_TYPE, this::setSplitOperationsByContentType);
  }

  /**
   * openapi-generator maps a single operation to a single method with a single {@code returnType},
   * keeping the first content-type schema and listing every produced media-type alphabetically in
   * {@code x-accepts}. For an operation that exposes several content-types with <em>different</em>
   * schemas this yields a single, mistyped method whose {@code Accept}/{@code Content-Type} default to
   * the alphabetically-first media-type.
   * <p>
   * This override mirrors the opt-in behaviour we intend to upstream into {@code DefaultCodegen}
   * ({@code splitOperationsByContentType}): it splits such operations into one method per content-type
   * variant. The day the core option ships, this whole override can be deleted and the option enabled
   * instead.
   * <p>
   * The logic is intentionally split in two layers so the upstream port is mechanical:
   * <ol>
   *   <li><b>computation</b> ({@link #responseAxis}/{@link #requestAxis}) enumerates the content-type
   *       variants of each axis, dedup-ed by resolved Java type;</li>
   *   <li><b>materialization</b> ({@link #materialize}) clones the {@link CodegenOperation} for each
   *       {@code (request x response)} combination and narrows its types, headers and operationId.</li>
   * </ol>
   */
  @Override
  public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
    objs = super.postProcessOperationsWithModels(objs, allModels);

    if (!splitOperationsByContentType) {
      return objs;
    }

    final OperationMap operations = objs.getOperations();
    if (operations == null || operations.getOperation() == null) {
      return objs;
    }

    final List<CodegenOperation> result = new ArrayList<>();
    for (CodegenOperation op : operations.getOperation()) {
      result.addAll(splitByContentType(op));
    }
    operations.setOperation(result);

    return objs;
  }

  // ---------------------------------------------------------------------------------------------
  // Layer 1 - variant computation (language-neutral: only reads already-resolved schemas)
  // ---------------------------------------------------------------------------------------------

  /**
   * Returns the variants of {@code op}: the unchanged operation when no split applies, or one
   * operation per {@code (request content-type x response content-type)} combination otherwise.
   */
  private List<CodegenOperation> splitByContentType(CodegenOperation op) {
    final List<Axis> requestAxis = requestAxis(op);
    final List<Axis> responseAxis = responseAxis(op);

    if (requestAxis.size() == 1 && responseAxis.size() == 1) {
      return List.of(op);
    }

    final List<CodegenOperation> variants = new ArrayList<>(requestAxis.size() * responseAxis.size());
    for (Axis request : requestAxis) {
      for (Axis response : responseAxis) {
        variants.add(materialize(op, request, response));
      }
    }
    return variants;
  }

  /** The request-body content-types to split on, or a single identity axis when no split applies. */
  private List<Axis> requestAxis(CodegenOperation op) {
    if (op.bodyParam == null) {
      return List.of(Axis.identity());
    }
    return axesOf(op.bodyParam.getContent(), null);
  }

  /** The success-response content-types to split on, or a single identity axis when no split applies. */
  private List<Axis> responseAxis(CodegenOperation op) {
    final CodegenResponse target = findMultiSchemaSuccessResponse(op);
    if (target == null) {
      return List.of(Axis.identity());
    }
    return axesOf(target.getContent(), target);
  }

  /**
   * Builds the axis variants from a {@code content} map, dedup-ed by resolved Java type and with the
   * preferred (JSON, else first) media-type first so it keeps the original operationId. Returns a
   * single identity axis when fewer than two distinct types remain.
   */
  private List<Axis> axesOf(LinkedHashMap<String, CodegenMediaType> content, CodegenResponse target) {
    if (content == null || content.size() < 2) {
      return List.of(Axis.identity());
    }
    final LinkedHashMap<String, CodegenMediaType> unique = dedupByDataType(content);
    if (unique.size() < 2) {
      return List.of(Axis.identity());
    }
    // Order the preferred (JSON, else first) media-type first so generated output is deterministic.
    final String preferred = preferredMediaType(unique);
    final List<Axis> axes = new ArrayList<>(unique.size());
    axes.add(new Axis(preferred, unique.get(preferred), target));
    for (Map.Entry<String, CodegenMediaType> entry : unique.entrySet()) {
      if (!entry.getKey().equals(preferred)) {
        axes.add(new Axis(entry.getKey(), entry.getValue(), target));
      }
    }
    return axes;
  }

  /**
   * Returns the method response — the response the generator derives the return type from: the lowest
   * 2xx code, or {@code "default"} — when it exposes at least two content-types resolving to different
   * schemas (different {@code dataType}). Returns {@code null} otherwise. Mirrors core
   * {@code DefaultCodegen#findMethodResponseCode} so the split stays consistent with the return type.
   */
  private CodegenResponse findMultiSchemaSuccessResponse(CodegenOperation op) {
    if (op.responses == null) {
      return null;
    }
    CodegenResponse methodResponse = null;
    for (CodegenResponse resp : op.responses) {
      if (resp.code != null && (resp.code.startsWith("2") || resp.code.equals("default"))) {
        if (methodResponse == null || methodResponse.code.compareTo(resp.code) > 0) {
          methodResponse = resp;
        }
      }
    }
    if (methodResponse == null) {
      return null;
    }
    final LinkedHashMap<String, CodegenMediaType> content = methodResponse.getContent();
    if (content == null || content.size() < 2 || dedupByDataType(content).size() < 2) {
      return null;
    }
    return methodResponse;
  }

  /** Keeps the first media-type of each distinct resolved Java type, preserving insertion order. */
  private LinkedHashMap<String, CodegenMediaType> dedupByDataType(LinkedHashMap<String, CodegenMediaType> content) {
    final LinkedHashMap<String, CodegenMediaType> unique = new LinkedHashMap<>();
    final Set<String> seenTypes = new LinkedHashSet<>();
    for (Map.Entry<String, CodegenMediaType> entry : content.entrySet()) {
      final CodegenProperty schema = entry.getValue() == null ? null : entry.getValue().getSchema();
      final String dataType = schema == null ? null : schema.dataType;
      if (seenTypes.add(String.valueOf(dataType))) {
        unique.put(entry.getKey(), entry.getValue());
      }
    }
    return unique;
  }

  /** The JSON media-type if present (it keeps the original operationId), otherwise the first one. */
  private String preferredMediaType(LinkedHashMap<String, CodegenMediaType> content) {
    for (String mediaType : content.keySet()) {
      if (isJsonMimeType(mediaType)) {
        return mediaType;
      }
    }
    return content.keySet().iterator().next();
  }

  // ---------------------------------------------------------------------------------------------
  // Layer 2 - materialization (Spring/Java specific: clones the operation and narrows it)
  // ---------------------------------------------------------------------------------------------

  /** Builds one operation variant for a {@code (request, response)} combination. */
  private CodegenOperation materialize(CodegenOperation original, Axis request, Axis response) {
    final CodegenOperation variant = shallowClone(original);
    variant.vendorExtensions = new HashMap<>(original.vendorExtensions);

    if (!response.isIdentity()) {
      applyResponseContentType(variant, original, response);
    }
    if (!request.isIdentity()) {
      applyRequestContentType(variant, original, request);
    }

    setOperationId(variant, variantOperationId(original.operationId, request, response));
    return variant;
  }

  /**
   * Narrows the variant to a single response content-type: derives the return type from its schema,
   * restricts {@code produces}/{@code x-accepts} to that media-type and narrows the success response
   * so the generated documentation annotations stay consistent.
   */
  private void applyResponseContentType(CodegenOperation variant, CodegenOperation original, Axis response) {
    applyReturnType(variant, response.media.getSchema());

    // In singleContentTypes mode (default here) the @RequestMapping produces is driven by x-accepts.
    variant.produces = singleMedia(response.mediaType);
    variant.hasProduces = true;
    variant.vendorExtensions.put("x-accepts", new String[]{response.mediaType});

    variant.responses = narrowResponses(original.responses, response.targetResponse, response.mediaType, response.media);
  }

  /**
   * Narrows the variant to a single request content-type: clones the body parameter, re-types it from
   * the media-type schema and restricts {@code consumes}/{@code x-content-type} to that media-type.
   */
  private void applyRequestContentType(CodegenOperation variant, CodegenOperation original, Axis request) {
    final CodegenParameter body = original.bodyParam.copy();
    applyBodyType(body, request.media.getSchema());
    body.contentType = request.mediaType;

    final LinkedHashMap<String, CodegenMediaType> singleContent = new LinkedHashMap<>();
    singleContent.put(request.mediaType, request.media);
    body.setContent(singleContent);

    variant.bodyParam = body;
    variant.bodyParams = new ArrayList<>(List.of(body));

    // allParams is shared by shallowClone; rebuild it so siblings keep the original body parameter.
    final List<CodegenParameter> allParams = new ArrayList<>(original.allParams.size());
    for (CodegenParameter param : original.allParams) {
      allParams.add(param.isBodyParam ? body : param);
    }
    variant.allParams = allParams;

    variant.consumes = singleMedia(request.mediaType);
    variant.hasConsumes = true;
    variant.vendorExtensions.put("x-content-type", request.mediaType);
  }

  /** Copies the response list, replacing the split target with a clone narrowed to {@code mediaType}. */
  private List<CodegenResponse> narrowResponses(List<CodegenResponse> responses, CodegenResponse target, String mediaType, CodegenMediaType cmt) {
    final List<CodegenResponse> narrowed = new ArrayList<>(responses.size());
    for (CodegenResponse resp : responses) {
      narrowed.add(resp == target ? narrowResponse(resp, mediaType, cmt) : resp);
    }
    return narrowed;
  }

  private CodegenResponse narrowResponse(CodegenResponse source, String mediaType, CodegenMediaType cmt) {
    final CodegenResponse copy = new CodegenResponse();
    copyMutableFields(source, copy, CodegenResponse.class);
    copy.headers.addAll(source.headers);

    final LinkedHashMap<String, CodegenMediaType> singleContent = new LinkedHashMap<>();
    singleContent.put(mediaType, cmt);
    copy.setContent(singleContent);

    final CodegenProperty schema = cmt.getSchema();
    if (schema != null) {
      copy.dataType = schema.dataType;
      copy.baseType = schema.complexType != null ? schema.complexType : schema.baseType;
      copy.containerType = schema.containerType;
      copy.isArray = schema.isArray;
      copy.isMap = schema.isMap;
      copy.isBinary = schema.isBinary;
      copy.isFile = schema.isFile;
    }
    return copy;
  }

  /** Mirrors {@code SpringCodegen#doDataTypeAssignment} to keep containers (List/Set/Map) consistent. */
  private void applyReturnType(CodegenOperation op, CodegenProperty schema) {
    if (schema == null) {
      return;
    }
    op.returnProperty = schema;
    op.returnBaseType = schema.complexType != null ? schema.complexType : schema.baseType;
    op.isResponseBinary = schema.isBinary;
    op.isResponseFile = schema.isFile;
    op.isArray = false;
    op.isMap = false;
    op.isVoid = false;
    op.returnContainer = null;

    final String dataType = schema.dataType;
    if (dataType == null) {
      op.returnType = "Void";
      op.isVoid = true;
    } else if (dataType.startsWith("List") || dataType.startsWith("java.util.List")) {
      op.returnType = innerType(dataType);
      op.returnContainer = "List";
      op.isArray = true;
    } else if (dataType.startsWith("Set") || dataType.startsWith("java.util.Set")) {
      op.returnType = innerType(dataType);
      op.returnContainer = "Set";
      op.isArray = true;
    } else if (dataType.startsWith("Map") || dataType.startsWith("java.util.Map")) {
      op.returnType = mapValueType(dataType);
      op.returnContainer = "Map";
      op.isMap = true;
    } else {
      op.returnType = dataType;
    }
    op.returnTypeIsPrimitive = op.returnBaseType == null || languageSpecificPrimitives().contains(op.returnBaseType);
  }

  /** Re-types a (body) parameter from a single media-type schema, keeping container consistency. */
  private void applyBodyType(CodegenParameter param, CodegenProperty schema) {
    if (schema == null) {
      return;
    }
    param.setSchema(schema);
    param.dataType = schema.dataType;
    param.baseType = schema.complexType != null ? schema.complexType : schema.baseType;
    param.isArray = schema.isArray;
    param.isMap = schema.isMap;
    param.isBinary = schema.isBinary;
    param.isFile = schema.isFile;
    param.isModel = schema.isModel;
    param.isPrimitiveType = schema.isPrimitiveType;
    param.isContainer = schema.isArray || schema.isMap;
    param.containerType = schema.containerType;
    param.items = schema.items;
  }

  private static String innerType(String dataType) {
    final int start = dataType.indexOf('<');
    final int end = dataType.lastIndexOf('>');
    return start > 0 && end > 0 ? dataType.substring(start + 1, end).trim() : dataType;
  }

  private static String mapValueType(String dataType) {
    final String typeArgs = innerType(dataType);
    final int comma = typeArgs.indexOf(',');
    return comma >= 0 ? typeArgs.substring(comma + 1).trim() : typeArgs;
  }

  /**
   * Deterministic, collision-free operationId for a variant. An axis with a single content-type keeps
   * the base id (e.g. {@code createReport}); as soon as an axis is split, <em>every</em> variant of
   * that axis is typed explicitly so none is ambiguous: a request media-type appends {@code With} + its
   * subtype token (e.g. {@code WithJson}, {@code WithXml}) and a response media-type appends {@code As}
   * + its subtype token (e.g. {@code AsJson}, {@code AsPdf}). The {@code With}/{@code As} markers keep
   * request and response axes unambiguous, e.g. {@code createReportWithXmlAsPdf}.
   */
  private String variantOperationId(String baseId, Axis request, Axis response) {
    final StringBuilder sb = new StringBuilder(baseId);
    if (!request.isIdentity()) {
      sb.append("With").append(camelize(subtypeToken(request.mediaType)));
    }
    if (!response.isIdentity()) {
      sb.append("As").append(camelize(subtypeToken(response.mediaType)));
    }
    return sb.toString();
  }

  /** Token derived from the media-type subtype (e.g. {@code directlog} from {@code application/directlog}). */
  private static String subtypeToken(String mediaType) {
    String subtype = mediaType.substring(mediaType.indexOf('/') + 1);
    subtype = subtype.replaceAll("\\+.*$", "");      // drop structured suffix (+json, +xml, ...)
    subtype = subtype.replaceAll("[^a-zA-Z0-9]+", "_");
    return subtype;
  }

  private void setOperationId(CodegenOperation op, String operationId) {
    op.operationId = operationId;
    op.operationIdCamelCase = camelize(operationId);
    op.operationIdLowerCase = operationId.toLowerCase(Locale.ROOT);
    op.operationIdSnakeCase = underscore(operationId);
    op.nickname = operationId;
  }

  private List<Map<String, String>> singleMedia(String mediaType) {
    final Map<String, String> entry = new HashMap<>();
    entry.put("mediaType", mediaType);
    if (isJsonMimeType(mediaType)) {
      entry.put("isJson", "true");
    } else if (isXmlMimeType(mediaType)) {
      entry.put("isXml", "true");
    }
    final List<Map<String, String>> media = new ArrayList<>();
    media.add(entry);
    return media;
  }

  /**
   * Shallow-clones a {@link CodegenOperation} by copying its public, non-final fields. Shared list
   * references (params, responses, ...) are intentionally reused; the fields that differ per variant
   * (returnType, produces, consumes, allParams, vendorExtensions, ...) are reassigned by the caller.
   */
  private CodegenOperation shallowClone(CodegenOperation source) {
    final CodegenOperation copy = new CodegenOperation();
    copyMutableFields(source, copy, CodegenOperation.class);
    copy.responseHeaders.addAll(source.responseHeaders);
    return copy;
  }

  /** Copies every non-static, non-final declared field of {@code type} from {@code source} to {@code target}. */
  private static <T> void copyMutableFields(T source, T target, Class<T> type) {
    for (Field field : type.getDeclaredFields()) {
      if (Modifier.isStatic(field.getModifiers()) || Modifier.isFinal(field.getModifiers())) {
        continue;
      }
      try {
        field.setAccessible(true);
        field.set(target, field.get(source));
      } catch (IllegalAccessException e) {
        throw new IllegalStateException("Unable to copy field " + type.getSimpleName() + "." + field.getName(), e);
      }
    }
  }

  /**
   * One content-type alternative on an axis (request or response). An <em>identity</em> axis
   * ({@code mediaType == null}) means "do not narrow this axis", used when the axis has a single type.
   */
  private static final class Axis {
    private final String mediaType;
    private final CodegenMediaType media;
    private final CodegenResponse targetResponse; // response axis only

    private Axis(String mediaType, CodegenMediaType media, CodegenResponse targetResponse) {
      this.mediaType = mediaType;
      this.media = media;
      this.targetResponse = targetResponse;
    }

    private static Axis identity() {
      return new Axis(null, null, null);
    }

    private boolean isIdentity() {
      return mediaType == null;
    }
  }
}
