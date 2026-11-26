package fr.lcdp.codegen;

import org.openapitools.codegen.CodegenConstants;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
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
