package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.Schema;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.AbstractJavaCodegen;
import org.openapitools.codegen.languages.JavaClientCodegen;
import org.openapitools.codegen.languages.features.BeanValidationFeatures;
import static org.openapitools.codegen.utils.StringUtils.camelize;

import java.nio.file.Paths;
import java.util.*;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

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
    this.apiTemplateFiles.put("jpfcc/apiWithUri.mustache", "WithUri.java");
  }

  private void removeSuportingFile(String templateName)
  {
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.getTemplateFile().equals(templateName);
    });
  }
}