package fr.lcdp.codegen;

import org.openapitools.codegen.CliOption;
import org.openapitools.codegen.CodegenOperation;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
import org.openapitools.codegen.languages.SpringCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.OperationMap;
import org.openapitools.codegen.model.OperationsMap;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SpringCloudFeignClientCodegen extends SpringCodegen {

  // ===============================================================================================
  // TEMPORARY: mirrors the opt-in openapi-generator core feature `splitOperationsByContentType`.
  // When that core option ships in the openapi-generator release this module depends on, delete the
  // option plumbing below, the postProcessOperationsWithModels override, and ContentTypeOperationSplitter,
  // then simply pass `splitOperationsByContentType=true`.
  // ===============================================================================================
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
   * Splits operations exposing several request/response content-types with different schemas into one
   * method per content-type, mirroring the opt-in core option {@code splitOperationsByContentType}. All
   * the logic lives in {@link ContentTypeOperationSplitter}; this override is just the delegation glue and
   * is meant to be deleted once the core option ships.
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

    final ContentTypeOperationSplitter splitter = new ContentTypeOperationSplitter(this);
    final List<CodegenOperation> result = new ArrayList<>();
    for (CodegenOperation op : operations.getOperation()) {
      result.addAll(splitter.split(op));
    }
    operations.setOperation(result);

    return objs;
  }
}
