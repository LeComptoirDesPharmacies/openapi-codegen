package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.JavaClientCodegen;


public class JavaPlayFeignClientCodegen extends JavaClientCodegen {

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
    return "java-play-feign-client";
  }

  /**
   * Returns human-friendly help for the generator.  Provide the consumer with help
   * tips, parameters here
   * 
   * @return A string value for the help message
   */
  public String getHelp() {
    return "Generates a java-play-feign-client server library.";
  }

  public JavaPlayFeignClientCodegen() {
    super();

    library = FEIGN;
    dateLibrary = "java8";
    testFolder = "";
    sourceFolder = "";
  }

  @Override
  public void processOpts() {
    super.processOpts();

    // Remvove unused files
    //Common files
    removeSuportingFile("pom.mustache");
    removeSuportingFile("build.gradle.mustache");
    removeSuportingFile("build.sbt.mustache");
    removeSuportingFile("settings.gradle.mustache");
    removeSuportingFile("gradle.properties.mustache");
    removeSuportingFile("manifest.mustache");
    removeSuportingFile("travis.mustache");
    removeSuportingFile("gradlew.mustache");
    removeSuportingFile("gradlew.bat.mustache");
    removeSuportingFile("gradle-wrapper.properties.mustache");
    removeSuportingFile("gradle-wrapper.jar");
    removeSuportingFile("git_push.sh.mustache");
    removeSuportingFile("gitignore.mustache");
    removeSuportingFile("ServerVariable.mustache");
    removeSuportingFile("ServerConfiguration.mustache");
    removeSuportingFile("openapi.mustache");
    removeSuportingFile("maven.yml.mustache");

    // Replace default ApiClient.mustache with ours
	String invokerFolder = (this.sourceFolder + '/' + this.invokerPackage).replace(".", "/");
    String apiFolder = (this.sourceFolder + '/' + this.apiPackage).replace(".", "/");

    this.supportingFiles.add(new SupportingFile("jpfcc/VersionRequestInterceptor.mustache", invokerFolder, "VersionRequestInterceptor.java"));
    this.supportingFiles.add(new SupportingFile("jpfcc/ApiClientFactory.mustache", invokerFolder, "ApiClientFactory.java"));
    this.supportingFiles.add(new SupportingFile("jpfcc/ApiClientConfiguration.mustache", invokerFolder, "ApiClientConfiguration.java"));

    // Change api.mustache file
    this.apiTemplateFiles.remove("api.mustache");
    this.apiTemplateFiles.put("jpfcc/api.mustache", ".java");
  }

  private void removeSuportingFile(String templateName) {
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.getTemplateFile().equals(templateName);
    });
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
