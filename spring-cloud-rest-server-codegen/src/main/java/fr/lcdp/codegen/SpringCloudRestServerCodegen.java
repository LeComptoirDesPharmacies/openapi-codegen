package fr.lcdp.codegen;

import io.swagger.v3.oas.models.security.SecurityScheme;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.SpringCodegen;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SpringCloudRestServerCodegen extends SpringCodegen {

  private static final String LCDP_API_KEY_NAME = "apiKeyAuth";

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
    return "spring-cloud-rest-server";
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

    // Replace default api.mustache with custom one
    this.apiTemplateFiles.remove("api.mustache");
    this.apiTemplateFiles.put("custom-scrsc/api.mustache", ".java");

    // Remove apiUtil
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("apiUtil.mustache");
    });

    // JWT Config
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/actuatorSecurityConfig.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "config").replace(".", File.separator), "ActuatorSecurityConfig.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/defaultSecurityConfig.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "config").replace(".", File.separator), "DefaultSecurityConfig.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/servicesSecurityConfig.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "config").replace(".", File.separator), "ServicesSecurityConfig.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/serviceWebSecurityConfigurerInterface.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "config").replace(".", File.separator), "ServiceWebSecurityConfigurer.java"));
    this.apiTemplateFiles.put("custom-scrsc/security/serviceWebSecurityConfigurer.mustache", "WebSecurityConfigurer.java");

    // JWT Security
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/invalidJwtAuthenticationException.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "InvalidJwtAuthenticationException.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/jsonWebTokenAuthentication.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "JsonWebTokenAuthentication.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/jwtAuthenticationEntryPoint.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "JwtAuthenticationEntryPoint.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/jwtSecurityConfigurer.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "JwtSecurityConfigurer.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/jwtTokenAuthenticationFilter.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "JwtTokenAuthenticationFilter.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/jwtTokenProvider.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "JwtTokenProvider.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/restRequest.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "RestRequest.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/securityConstants.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "security" + File.separator + "jwt").replace(".", File.separator), "SecurityConstants.java"));

	// Utils
    this.supportingFiles.add(new SupportingFile("custom-scrsc/linkUtils.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "utils").replace(".", File.separator), "LinkUtils.java"));

    // Exception
    this.supportingFiles.add(new SupportingFile("custom-scrsc/exception/restException.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "exception").replace(".", File.separator), "RestException.java"));
    this.supportingFiles.add(new SupportingFile("custom-scrsc/exception/errorController.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "exception").replace(".", File.separator), "ErrorController.java"));
  }

  @Override
  public List<CodegenSecurity> fromSecurity(Map<String, SecurityScheme> securitySchemeMap) {
    List<CodegenSecurity> securities = super.fromSecurity(securitySchemeMap);

    return securities.stream()
            .filter(security -> !security.name.equals(LCDP_API_KEY_NAME))
            .collect(Collectors.toList());
  }

}