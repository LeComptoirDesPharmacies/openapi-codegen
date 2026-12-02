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
    this.setRequestMappingMode(RequestMappingMode.api_interface);
    this.setLibrary("spring-cloud");
    this.setUseTags(true);
  }

  @Override
  public void processOpts() {
    super.processOpts();

    // Since 7.x the pom can come from pom.mustache, pom-sb3.mustache or pom-sb4.mustache depending on the Spring Boot version
    supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().matches("pom(-sb[34])?\\.mustache"));
    supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().equals("README.mustache"));

    // Remove apiUtil
    supportingFiles.removeIf(supportingFile -> supportingFile.getTemplateFile().equals("apiUtil.mustache"));

    // JWT Config
    this.supportingFiles.add(new SupportingFile("custom-scrsc/security/actuatorSecurityConfig.mustache", (this.sourceFolder + File.separator + this.invokerPackage + File.separator + "config").replace(".", File.separator), "ActuatorSecurityConfig.java"));
    this.apiTemplateFiles.put("custom-scrsc/security/serviceWebSecurityConfig.mustache", "WebSecurityConfig.java");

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

  /**
   * Workaround of https://github.com/OpenAPITools/openapi-generator/pull/25227 (issue #25226):
   * remove once that PR ships in the openapi-generator release we consume (LDS-6400).
   *
   * <p>Since 7.26.0 the core types the discriminator getter of a oneOf interface with the schema its
   * property references, via toModelName, without checking that this schema is a generated model. A
   * plain alias of a primitive (FactoryType: type string + pattern) is inlined everywhere else, so the
   * interface declared a getter returning a class that does not exist and the generated code did not
   * compile. Resolve such an alias to its primitive type, as 7.25.0 did; an enum or a model keeps its
   * class.
   */
  @Override
  protected org.openapitools.codegen.CodegenDiscriminator createDiscriminator(String schemaName, io.swagger.v3.oas.models.media.Schema schema) {
    final org.openapitools.codegen.CodegenDiscriminator discriminator = super.createDiscriminator(schemaName, schema);
    if (discriminator == null || discriminator.getPropertyType() == null) {
      return discriminator;
    }
    final java.util.Map<String, io.swagger.v3.oas.models.media.Schema> schemas = org.openapitools.codegen.utils.ModelUtils.getSchemas(openAPI);
    for (String name : schemas.keySet()) {
      if (!discriminator.getPropertyType().equals(toModelName(name))) {
        continue;
      }
      final io.swagger.v3.oas.models.media.Schema unaliased = org.openapitools.codegen.utils.ModelUtils.unaliasSchema(
          openAPI, new io.swagger.v3.oas.models.media.Schema<>().$ref("#/components/schemas/" + name), schemaMapping);
      if (unaliased.get$ref() == null) {
        discriminator.setPropertyType(getTypeDeclaration(unaliased));
      }
      break;
    }
    return discriminator;
  }
}
