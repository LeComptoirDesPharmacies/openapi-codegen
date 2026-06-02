package fr.lcdp.codegen;

import org.openapitools.codegen.CodegenMediaType;
import org.openapitools.codegen.CodegenOperation;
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
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.openapitools.codegen.utils.StringUtils.camelize;
import static org.openapitools.codegen.utils.StringUtils.underscore;

public class SpringCloudFeignClientCodegen extends SpringCodegen {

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
  }

  /**
   * openapi-generator maps a single operation to a single method with a single {@code returnType},
   * keeping the first content-type schema and listing every produced media-type alphabetically in
   * {@code x-accepts}. For a 2xx response that exposes several content-types with <em>different</em>
   * schemas (e.g. {@code application/json -> PaginatedOrders} and {@code application/directlog ->
   * string/binary}) this yields a single, mistyped method whose {@code Accept} header defaults to the
   * alphabetically-first media-type ({@code SpringMvcContract} only reads {@code produces[0]}).
   * <p>
   * This override splits such operations into one method per content-type: each variant keeps a single
   * {@code produces}/{@code Accept} entry and a {@code returnType} derived from that media-type schema.
   */
  @Override
  public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
    objs = super.postProcessOperationsWithModels(objs, allModels);

    final OperationMap operations = objs.getOperations();
    if (operations == null || operations.getOperation() == null) {
      return objs;
    }

    final List<CodegenOperation> result = new ArrayList<>();
    for (CodegenOperation op : operations.getOperation()) {
      result.addAll(splitByResponseContentType(op));
    }
    operations.setOperation(result);

    return objs;
  }

  /**
   * Returns the variants of {@code op}: a singleton with the unchanged operation when no split is
   * needed, or one operation per content-type of the eligible success response (preferred media-type
   * first, keeping the original {@code operationId}).
   */
  private List<CodegenOperation> splitByResponseContentType(CodegenOperation op) {
    final CodegenResponse target = findMultiSchemaSuccessResponse(op);
    if (target == null) {
      return List.of(op);
    }

    final LinkedHashMap<String, CodegenMediaType> content = target.getContent();
    final String preferred = preferredMediaType(content);

    final List<CodegenOperation> variants = new ArrayList<>();
    variants.add(buildVariant(op, target, preferred, content.get(preferred), true));
    for (Map.Entry<String, CodegenMediaType> entry : content.entrySet()) {
      if (!entry.getKey().equals(preferred)) {
        variants.add(buildVariant(op, target, entry.getKey(), entry.getValue(), false));
      }
    }
    return variants;
  }

  /**
   * Finds the first 2xx response that exposes at least two content-types resolving to different
   * schemas (different {@code dataType}). Returns {@code null} when the operation is unambiguous.
   */
  private CodegenResponse findMultiSchemaSuccessResponse(CodegenOperation op) {
    if (op.responses == null) {
      return null;
    }
    for (CodegenResponse resp : op.responses) {
      if (!resp.is2xx) {
        continue;
      }
      final LinkedHashMap<String, CodegenMediaType> content = resp.getContent();
      if (content == null || content.size() < 2) {
        continue;
      }
      final long distinctSchemas = content.values().stream()
          .map(cmt -> cmt.getSchema() == null ? null : cmt.getSchema().dataType)
          .distinct()
          .count();
      if (distinctSchemas >= 2) {
        return resp;
      }
    }
    return null;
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

  /**
   * Builds an operation variant typed for a single {@code mediaType}: shallow-clones the source
   * operation, narrows {@code produces}/{@code x-accepts} to that media-type, derives the return type
   * from its schema and, for non-preferred media-types, suffixes the {@code operationId}.
   */
  private CodegenOperation buildVariant(CodegenOperation original, CodegenResponse target, String mediaType, CodegenMediaType cmt, boolean preferred) {
    final CodegenOperation variant = shallowClone(original);

    if (!preferred) {
      setOperationId(variant, original.operationId + camelize(suffixFor(mediaType)));
    }

    applyReturnType(variant, cmt.getSchema());

    // Single produces -> the generated @RequestMapping carries one Accept (fixes the produces[0] bug).
    // In singleContentTypes mode (default here) the @RequestMapping produces is driven by x-accepts.
    variant.produces = singleProduces(mediaType);
    variant.hasProduces = true;
    variant.vendorExtensions = new HashMap<>(original.vendorExtensions);
    variant.vendorExtensions.put("x-accepts", new String[]{mediaType});

    // Narrow the success response to this single media-type so the generated documentation
    // annotations (@ApiResponse/@Content) stay consistent with the method's return type.
    variant.responses = narrowResponses(original.responses, target, mediaType, cmt);

    return variant;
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

  /** Deterministic operationId suffix derived from the media-type subtype (e.g. {@code directlog}). */
  private static String suffixFor(String mediaType) {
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

  private List<Map<String, String>> singleProduces(String mediaType) {
    final Map<String, String> entry = new HashMap<>();
    entry.put("mediaType", mediaType);
    if (isJsonMimeType(mediaType)) {
      entry.put("isJson", "true");
    } else if (isXmlMimeType(mediaType)) {
      entry.put("isXml", "true");
    }
    final List<Map<String, String>> produces = new ArrayList<>();
    produces.add(entry);
    return produces;
  }

  /**
   * Shallow-clones a {@link CodegenOperation} by copying its public, non-final fields. Shared list
   * references (params, responses, ...) are intentionally reused; the fields that differ per variant
   * (returnType, produces, vendorExtensions, ...) are reassigned by the caller.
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
}
