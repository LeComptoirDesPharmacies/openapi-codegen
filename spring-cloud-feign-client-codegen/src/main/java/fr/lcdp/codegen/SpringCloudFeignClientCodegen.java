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
    this.supportingFiles.add(new SupportingFile("custom-scfcc/authorizationTokenSetCondition.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "AuthorizationTokenSetCondition.java"));
    this.supportingFiles.add(new SupportingFile("custom-scfcc/overrideApiKeyRequestInterceptor.mustache", (this.sourceFolder + File.separator + this.configPackage).replace(".", File.separator), "OverrideApiKeyRequestInterceptor.java"));

    // Modify ApiClient
    this.apiTemplateFiles.remove("apiClient.mustache");
    this.apiTemplateFiles.put("custom-scfcc/apiClient.mustache", "Client.java");
    this.apiTemplateFiles.put("custom-scfcc/apiWithUriClient.mustache", "WithUriClient.java");

    // Modify Api
    this.apiTemplateFiles.remove("api.mustache");
    this.apiTemplateFiles.put("custom-scfcc/api.mustache", ".java");
    this.apiTemplateFiles.put("custom-scfcc/apiWithUri.mustache", "WithUri.java");
  }

}