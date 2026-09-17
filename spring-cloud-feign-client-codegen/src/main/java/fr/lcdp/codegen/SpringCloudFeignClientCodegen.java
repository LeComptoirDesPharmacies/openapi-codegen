package fr.lcdp.codegen;

import org.openapitools.codegen.CodegenConstants;
import org.openapitools.codegen.CodegenOperation;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
import org.openapitools.codegen.languages.SpringCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.OperationMap;
import org.openapitools.codegen.model.OperationsMap;

import java.io.File;
import java.util.List;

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

    // The core reads splitOperationsByContentType from the global properties
    // (--global-property), which is how it is meant to be turned on. Our consumers set it as a
    // configOption back when this generator carried the option itself, so honour that spelling
    // too: dropping it would leave their setting silently no longer splitting (LDS-5795).
    if (additionalProperties.containsKey(CodegenConstants.SPLIT_OPERATIONS_BY_CONTENT_TYPE)) {
      setSplitOperationsByContentType(Boolean.parseBoolean(
          String.valueOf(additionalProperties.get(CodegenConstants.SPLIT_OPERATIONS_BY_CONTENT_TYPE))));
    }
  }

  /**
   * Narrows the content-type of each operation variant produced by the core option
   * {@code splitOperationsByContentType} down to the single media-type that variant is about.
   *
   * <p>{@code x-accepts} and {@code x-content-type} are computed by
   * {@code AbstractJavaCodegen.preprocessOpenAPI}, which runs <em>before</em> the core splits the
   * operation, so every variant inherits the full media-type list of the operation it came from. The
   * JavaSpring templates render {@code produces} from {@code x-accepts} and {@code consumes} from
   * {@code x-content-type} when {@code singleContentTypes} is on (it is, for the spring-cloud library),
   * and {@code SpringMvcContract} only ever reads {@code produces[0]} — alphabetically first, since
   * {@code getProducesInfo} returns a sorted set. Left untouched, a variant typed on one media-type
   * would therefore be called with the {@code Accept} of another one (LDS-5795).
   *
   * <p>Delete once the core narrows those extensions itself (upstream follow-up).
   */
  @Override
  public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
    objs = super.postProcessOperationsWithModels(objs, allModels);

    final OperationMap operations = objs.getOperations();
    if (operations == null || operations.getOperation() == null) {
      return objs;
    }

    for (CodegenOperation op : operations.getOperation()) {
      narrowToVariantMediaType(op, CodegenConstants.X_CONTENT_TYPE_VARIANT_RESPONSE, "x-accepts");
      narrowToVariantMediaType(op, CodegenConstants.X_CONTENT_TYPE_VARIANT_REQUEST, "x-content-type");
    }

    return objs;
  }

  /**
   * Rewrites {@code extension} to the single media-type carried by {@code variantExtension}, when the
   * operation is a variant on that axis. {@code x-accepts} is a media-type array, {@code x-content-type}
   * a single one, so each is written back in the shape its template expects.
   */
  private void narrowToVariantMediaType(CodegenOperation op, String variantExtension, String extension) {
    final Object mediaType = op.vendorExtensions.get(variantExtension);
    if (mediaType == null) {
      return;
    }
    if ("x-accepts".equals(extension)) {
      op.vendorExtensions.put(extension, new String[]{String.valueOf(mediaType)});
    } else {
      op.vendorExtensions.put(extension, String.valueOf(mediaType));
    }
  }
}
