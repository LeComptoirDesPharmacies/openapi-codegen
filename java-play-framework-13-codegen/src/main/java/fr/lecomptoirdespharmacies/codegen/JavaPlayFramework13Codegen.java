package fr.lecomptoirdespharmacies.codegen;

import io.swagger.v3.oas.models.media.Schema;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.AbstractJavaCodegen;
import org.openapitools.codegen.languages.features.BeanValidationFeatures;
import static org.openapitools.codegen.utils.StringUtils.camelize;

import java.nio.file.Paths;
import java.util.*;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JavaPlayFramework13Codegen extends AbstractJavaCodegen implements BeanValidationFeatures {

  protected String apiVersion = "1.0.0";
  protected String moduleName = "openapi-module";
  protected String appFolder = "app";
  protected String confFolder = "conf";
  protected String publicFolder = "public";
  protected String apiFolder = "controllers";
  protected String modelFolder = "apimodels";

  // Flags from standard Java Play Framework
  public static final String CONTROLLER_ONLY = "controllerOnly";
  public static final String USE_INTERFACES = "useInterfaces";
  public static final String HANDLE_EXCEPTIONS = "handleExceptions";
  public static final String WRAP_CALLS = "wrapCalls";
  public static final String USE_SWAGGER_UI = "useSwaggerUI";
  protected boolean controllerOnly = false;
  protected boolean useInterfaces = true;
  protected boolean useBeanValidation = false;
  protected boolean handleExceptions = false;
  protected boolean wrapCalls = false;
  protected boolean useSwaggerUI = true;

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
    return "java-play-framework-13";
  }

  /**
   * Returns human-friendly help for the generator.  Provide the consumer with help
   * tips, parameters here
   * 
   * @return A string value for the help message
   */
  public String getHelp() {
    return "Generates a java-play-framework-13 server library.";
  }

  public JavaPlayFramework13Codegen() {
    super();

    /**
     * Template Location.  This is the location which templates will be read from.  The generator
     * will use the resource stream to attempt to read the templates.
     */
    templateDir = "JavaPlayFramework13";
    modelPackage = "apimodels";

    additionalProperties.put("java8", true);
    additionalProperties.put("jackson", "true");

    //Custom options for this generator
    cliOptions.add(createBooleanCliWithDefault(CONTROLLER_ONLY, "Whether to generate only API interface stubs without the server files.", controllerOnly));
    cliOptions.add(createBooleanCliWithDefault(USE_BEANVALIDATION, "Use BeanValidation API annotations", useBeanValidation));
    cliOptions.add(createBooleanCliWithDefault(USE_INTERFACES, "Makes the controllerImp implements an interface to facilitate automatic completion when updating from version x to y of your spec", useInterfaces));
    cliOptions.add(createBooleanCliWithDefault(HANDLE_EXCEPTIONS, "Add a 'throw exception' to each controller function. Add also a custom error handler where you can put your custom logic", handleExceptions));
    cliOptions.add(createBooleanCliWithDefault(WRAP_CALLS, "Add a wrapper to each controller function to handle things like metrics, response modification, etc..", wrapCalls));
    cliOptions.add(createBooleanCliWithDefault(USE_SWAGGER_UI, "Add a route to /api which show your documentation in swagger-ui. Will also import needed dependencies", useSwaggerUI));
  }

  @Override
  public void processOpts() {
    super.processOpts();

    // clear model and api doc template as this codegen
    // does not support auto-generated markdown doc at the moment
    //TODO: add doc templates
    modelDocTemplateFiles.remove("model_doc.mustache");
    apiDocTemplateFiles.remove("api_doc.mustache");

    // We remove the default api.mustache that is used
    apiTemplateFiles.remove("api.mustache");

    // Remove API test templates
    apiTestTemplateFiles.clear();

    // Flags from standard generator
    if (additionalProperties.containsKey(CONTROLLER_ONLY)) {
      this.setControllerOnly(convertPropertyToBoolean(CONTROLLER_ONLY));
    }
    writePropertyBack(CONTROLLER_ONLY, controllerOnly);

    if (additionalProperties.containsKey(USE_BEANVALIDATION)) {
      this.setUseBeanValidation(convertPropertyToBoolean(USE_BEANVALIDATION));
    }
    writePropertyBack(USE_BEANVALIDATION, useBeanValidation);

    if (additionalProperties.containsKey(USE_INTERFACES)) {
      this.setUseInterfaces(convertPropertyToBoolean(USE_INTERFACES));
    }
    writePropertyBack(USE_INTERFACES, useInterfaces);

    if (additionalProperties.containsKey(HANDLE_EXCEPTIONS)) {
      this.setHandleExceptions(convertPropertyToBoolean(HANDLE_EXCEPTIONS));
    }
    writePropertyBack(HANDLE_EXCEPTIONS, handleExceptions);

    if (additionalProperties.containsKey(WRAP_CALLS)) {
      this.setWrapCalls(convertPropertyToBoolean(WRAP_CALLS));
    }
    writePropertyBack(WRAP_CALLS, wrapCalls);

    if (additionalProperties.containsKey(USE_SWAGGER_UI)) {
      this.setUseSwaggerUI(convertPropertyToBoolean(USE_SWAGGER_UI));
    }
    writePropertyBack(USE_SWAGGER_UI, useSwaggerUI);

    // Deduce moduleName from parent directory or set forced
    if (this.additionalProperties.containsKey("moduleName")) {
      this.moduleName = ((String)this.additionalProperties.get("moduleName"));
    }
    else
    {
      this.moduleName = Paths.get(this.outputFolder).getFileName().toString();
    }

    this.setApiPackage(apiFolder + "." + moduleName);
    this.additionalProperties.put("apiPackage", this.apiPackage);

    // Add properties to templtizable values
    /**
     * Additional Properties.  These values can be passed to the templates and
     * are available in models, apis, and supporting files
     */
    additionalProperties.put("apiVersion", apiVersion);
    /**
     * Additional Properties.  These values can be passed to the templates and
     * are available in models, apis, and supporting files
     */
    additionalProperties.put("moduleName", moduleName);

    /**
     * Models.  You can write model files using the modelTemplateFiles map.
     * if you want to create one template for file, you can do so here.
     * for multiple files for model, just put another entry in the `modelTemplateFiles` with
     * a different extension
     */
    // NOTHING TO DO : MODEL IS DONE BY PARENT CLASS

    /**
     * Api classes.  You can write classes for each Api file with the apiTemplateFiles map.
     * as with models, add multiple entries with different extensions for multiple files per
     * class
     */

    apiTemplateFiles.put(
            "newApiController.mustache",   // the template to use
            "Controller.java");       // the extension for each file to write
    apiTemplateFiles.put(
            "newApi.mustache",   // the template to use
            "ControllerImp.java");       // the extension for each file to write
    apiTemplateFiles.put(
            "newApiInterface.mustache",   // the template to use
            "ControllerImpInterface.java");       // the extension for each file to write

    /**
     * Supporting Files.  You can write single files for the generator with the
     * entire object tree available.  If the input file has a suffix of `.mustache
     * it will be processed by the template engine.  Otherwise, it will be copied
     */
    // Root folder
    supportingFiles.add(new SupportingFile("README.mustache",
            "", "README"));
    supportingFiles.add(new SupportingFile("LICENSE.mustache",
            "", "LICENSE"));
    supportingFiles.add(new SupportingFile("build.mustache",
            "",
            "build.sbt"));

    //Conf folder
    supportingFiles.add(new SupportingFile("logback.mustache",
            confFolder,
            "logback.xml"));
    supportingFiles.add(new SupportingFile("application.mustache",
            confFolder,
            moduleName + ".conf"));
    supportingFiles.add(new SupportingFile("routes.mustache",   // the input template or file
            confFolder,                                                       // the destination folder, relative `outputFolder`
            moduleName + ".routes"));                                  // the output file

    // App/Utils folder
    supportingFiles.add(new SupportingFile("openapiUtils.mustache",
            appFolder + "/openapitools",
            "OpenAPIUtils.java"));
    //App/Controllers
    supportingFiles.add(new SupportingFile("openapi.mustache",
            publicFolder,
            "openapi.json"));
    supportingFiles.add(new SupportingFile("apiDocController.mustache",
            String.format(Locale.ROOT, appFolder + "/%s", apiFolder.replace(".", File.separator)),
            "ApiDocController.java"));
    supportingFiles.add(new SupportingFile("assetsController.mustache",
            String.format(Locale.ROOT, appFolder + "/%s", apiFolder.replace(".", File.separator)),
            "Assets.scala"));

    additionalProperties.put("javaVersion", "1.8");
    additionalProperties.put("jdk8", "true");
    typeMapping.put("date", "LocalDate");
    typeMapping.put("DateTime", "OffsetDateTime");
    importMapping.put("LocalDate", "java.time.LocalDate");
    importMapping.put("OffsetDateTime", "java.time.OffsetDateTime");

    importMapping.put("InputStream", "java.io.InputStream");
    typeMapping.put("file", "InputStream");
  }

  /**
   * Escapes a reserved word as defined in the `reservedWords` array. Handle escaping
   * those terms here.  This logic is only called if a variable matches the reserved words
   * 
   * @return the escaped term
   */
  @Override
  public String escapeReservedWord(String name) {
    return "_" + name;  // add an underscore to the name
  }

  /**
   * Location to write model files.  You can use the modelPackage() as defined when the class is
   * instantiated
   */
  public String modelFileFolder() {
    return outputFolder + "/" + appFolder + "/" + modelFolder.replace('.', File.separatorChar);
  }

  /**
   * Location to write api files.  You can use the apiPackage() as defined when the class is
   * instantiated
   */
  @Override
  public String apiFileFolder() {
    return outputFolder + "/" + appFolder + "/" + apiFolder.replace('.', File.separatorChar);
  }

  /**
   * Location to write api doc files.  You can use the apiPackage() as defined when the class is
   * instantiated
   */
  @Override
  public String apiDocFileFolder() {
    return this.outputFolder + "/" + appFolder + "/" + apiFolder.replace('.', File.separatorChar);
  }

  /**
   * override with any special text escaping logic to handle unsafe
   * characters so as to avoid code injection
   *
   * @param input String to be cleaned up
   * @return string with unsafe characters removed or escaped
   */
  @Override
  public String escapeUnsafeCharacters(String input) {
    //TODO: check that this logic is safe to escape unsafe characters to avoid code injection
    return input;
  }

  /**
   * Escape single and/or double quote to avoid code injection
   *
   * @param input String to be cleaned up
   * @return string with quotation mark removed or escaped
   */
  public String escapeQuotationMark(String input) {
    //TODO: check that this logic is safe to escape quotation mark to avoid code injection
    return input.replace("\"", "\\\"");
  }

  // FOLLOWING CODE COME FROM Java-Play-Framework standard generator

  @Override
  public void postProcessModelProperty(CodegenModel model, CodegenProperty property) {
    super.postProcessModelProperty(model, property);

    //We don't use annotation anymore
    model.imports.remove("ApiModelProperty");
    model.imports.remove("ApiModel");
  }

  @Override
  public CodegenModel fromModel(String name, Schema model) {
    CodegenModel codegenModel = super.fromModel(name, model);
    if (codegenModel.description != null) {
      codegenModel.imports.remove("ApiModel");
    }
    return codegenModel;
  }

  public void setControllerOnly(boolean controllerOnly) {
    this.controllerOnly = controllerOnly;
  }

  public void setUseInterfaces(boolean useInterfaces) {
    this.useInterfaces = useInterfaces;
  }

  public void setUseBeanValidation(boolean useBeanValidation) {
    this.useBeanValidation = useBeanValidation;
  }

  public void setHandleExceptions(boolean handleExceptions) {
    this.handleExceptions = handleExceptions;
  }

  public void setWrapCalls(boolean wrapCalls) {
    this.wrapCalls = wrapCalls;
  }

  public void setUseSwaggerUI(boolean useSwaggerUI) {
    this.useSwaggerUI = useSwaggerUI;
  }

  @Override
  public Map<String, Object> postProcessOperationsWithModels(Map<String, Object> objs, List<Object> allModels) {
    Map<String, Object> operations = (Map<String, Object>) objs.get("operations");
    if (operations != null) {
      List<CodegenOperation> ops = (List<CodegenOperation>) operations.get("operation");
      for (CodegenOperation operation : ops) {

        for (CodegenParameter param : operation.allParams) {
          if (param.isFormParam && param.isFile) {
            param.dataType = "Http.MultipartFormData.FilePart";
          }
        }

        for (CodegenParameter param : operation.formParams) {
          if (param.isFile) {
            param.dataType = "Http.MultipartFormData.FilePart";
          }
        }

        Pattern pathVariableMatcher = Pattern.compile("\\{([^}]+)}");
        Matcher match = pathVariableMatcher.matcher(operation.path);
        while (match.find()) {
          String completeMatch = match.group();
          String replacement = ":" + camelize(match.group(1), true);
          operation.path = operation.path.replace(completeMatch, replacement);
        }

        if (operation.returnType != null) {
          if (operation.returnType.equals("Boolean")) {
            operation.vendorExtensions.put("missingReturnInfoIfNeeded", "true");
          }
          if (operation.returnType.equals("BigDecimal")) {
            operation.vendorExtensions.put("missingReturnInfoIfNeeded", "1.0");
          }
          if (operation.returnType.startsWith("List")) {
            String rt = operation.returnType;
            int end = rt.lastIndexOf(">");
            if (end > 0) {
              operation.returnType = rt.substring("List<".length(), end).trim();
              operation.returnTypeIsPrimitive = languageSpecificPrimitives().contains(operation.returnType) || operation.returnType == null;
              operation.returnContainer = "List";
            }
          } else if (operation.returnType.startsWith("Map")) {
            String rt = operation.returnType;
            int end = rt.lastIndexOf(">");
            if (end > 0) {
              operation.returnType = rt.substring("Map<".length(), end).split(",")[1].trim();
              operation.returnTypeIsPrimitive = languageSpecificPrimitives().contains(operation.returnType) || operation.returnType == null;
              operation.returnContainer = "Map";
            }
          } else if (operation.returnType.startsWith("Set")) {
            String rt = operation.returnType;
            int end = rt.lastIndexOf(">");
            if (end > 0) {
              operation.returnType = rt.substring("Set<".length(), end).trim();
              operation.returnTypeIsPrimitive = languageSpecificPrimitives().contains(operation.returnType) || operation.returnType == null;
              operation.returnContainer = "Set";
            }
          }
        }
      }
    }

    return objs;
  }

  private CliOption createBooleanCliWithDefault(String optionName, String description, boolean defaultValue) {
    CliOption defaultOption = CliOption.newBoolean(optionName, description);
    defaultOption.setDefault(Boolean.toString(defaultValue));
    return defaultOption;
  }

  @Override
  public Map<String, Object> postProcessSupportingFileData(Map<String, Object> objs) {
    generateJSONSpecFile(objs);
    return super.postProcessSupportingFileData(objs);
  }
}