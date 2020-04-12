package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.SpringCodegen;

import java.io.File;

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

    // May be removed in the future
    customInit();
  }

  @Override
  public void processOpts() {
    super.processOpts();

    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("pom.mustache");
    });
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("README.mustache");
    });

    // Modify ClientConfiguration to load token from spring security context
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("clientConfiguration.mustache");
    });
    this.supportingFiles.add(new SupportingFile("custom-scfcc/clientConfiguration.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "ClientConfiguration.java"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/authorizationToken.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "AuthorizationToken.java"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/dynamicApiKeyRequestInterceptor.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "DynamicApiKeyRequestInterceptor.java"));

    // Modify ApiClient
    this.apiTemplateFiles.remove("apiClient.mustache");
    this.apiTemplateFiles.put("custom-scfcc/apiClient.mustache", "Client.java");
    this.apiTemplateFiles.put("custom-scfcc/apiWithUriClient.mustache", "WithUriClient.java");

    // Modify Api
    this.apiTemplateFiles.remove("api.mustache");
    this.apiTemplateFiles.put("custom-scfcc/api.mustache", ".java");
    this.apiTemplateFiles.put("custom-scfcc/apiWithUri.mustache", "WithUri.java");

    customProcessOpts();
  }


  /** IMPORTANT NOTE : WAITING FOR https://github.com/OpenAPITools/openapi-generator/issues/15#issuecomment-607852463
   * I INSPIRE MYSELF FROM https://github.com/mmalygin/openapi-generator/commit/3303da5e39dcd2d5b5812ef73452ded0b9d413b8
   * IN ORDER TO MAKE ONEOF WORKING. PLEASE REMOVE THE FOLLOWING WHEN ALL WILL BE AVAILABLE FOR SPRING
   * HERE ARE THE MUSTACHE TO DELETE WHEN DELETING THIS PATCH :
   * - custom-sfcc/model.mustache
   * - custom-sfcc/oneof_interface.mustache
   * - custom-sfcc/pojo.mustache
   *
   * You can see this too : https://github.com/OpenAPITools/openapi-generator/issues/5381#issuecomment-593302627
   * **/
  public static final String USE_ONEOF_INTERFACES = "useOneOfInterfaces";

  private void customInit()
  {
    cliOptions.add(CliOption.newBoolean(USE_ONEOF_INTERFACES, "Generate interfaces for OneOf types", useOneOfInterfaces));

    // Force use oneof interfaces for our generated code
    additionalProperties.put(USE_ONEOF_INTERFACES, true);
  }

  private void customProcessOpts()
  {
      // Patch temporary some files
      this.modelTemplateFiles.remove("model.mustache");
      this.modelTemplateFiles.put("custom-scfcc/model.mustache", ".java");

      if(additionalProperties.containsKey(USE_ONEOF_INTERFACES)) {
          useOneOfInterfaces = Boolean.valueOf(additionalProperties.get(USE_ONEOF_INTERFACES).toString());
          addOneOfInterfaceImports = useOneOfInterfaces;
      }
  }

}