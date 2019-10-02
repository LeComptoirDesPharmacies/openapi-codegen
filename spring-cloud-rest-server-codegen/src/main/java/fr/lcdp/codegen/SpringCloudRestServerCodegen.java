package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.SpringCodegen;

import static org.openapitools.codegen.utils.StringUtils.camelize;

public class SpringCloudRestServerCodegen extends SpringCodegen {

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
    return "spring-cloud";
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

  public SpringCloudRestServerCodegen() {
    super();

    /**
     * Template Location.  This is the location which templates will be read from.  The generator
     * will use the resource stream to attempt to read the templates.
     */
    interfaceOnly = true;
    skipDefaultInterface = true;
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

    // Replace default api.mustache with custom one
    this.apiTemplateFiles.remove("api.mustache");
    this.apiTemplateFiles.put("customApi.mustache", ".java");
  }

}