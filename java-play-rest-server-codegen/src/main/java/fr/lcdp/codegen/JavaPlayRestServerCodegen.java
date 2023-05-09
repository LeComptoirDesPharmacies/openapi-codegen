package fr.lcdp.codegen;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.google.common.base.Splitter;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.tags.Tag;
import org.apache.commons.io.FilenameUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.AbstractJavaCodegen;
import org.openapitools.codegen.languages.features.BeanValidationFeatures;
import org.openapitools.codegen.meta.features.DocumentationFeature;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.ModelsMap;
import org.openapitools.codegen.model.OperationMap;
import org.openapitools.codegen.model.OperationsMap;
import org.openapitools.codegen.utils.ModelUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.openapitools.codegen.utils.OnceLogger.once;
import static org.openapitools.codegen.utils.StringUtils.camelize;

import java.lang.reflect.Array;
import java.util.*;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static org.openapitools.codegen.utils.CamelizeOption.LOWERCASE_FIRST_LETTER;

public class JavaPlayRestServerCodegen extends AbstractJavaCodegen implements BeanValidationFeatures {

  private static final Logger LOGGER = LoggerFactory.getLogger(JavaPlayRestServerCodegen.class);

  protected String apiVersion = "1.0.0";
  protected String confFolder = "conf";
  protected String publicFolder = "public";

  // Flags from standard Java Play Framework
  public static final String CONTROLLER_ONLY = "controllerOnly";
  public static final String USE_INTERFACES = "useInterfaces";
  public static final String HANDLE_EXCEPTIONS = "handleExceptions";
  public static final String WRAP_CALLS = "wrapCalls";
  public static final String USE_SWAGGER_UI = "useSwaggerUI";
  public static final String SUPPORT_ASYNC = "supportAsync";
  public static final String X_JWKS_URL = "x-jwksUrl";
  public static final String X_TOKEN_INTROSPECT_URL = "x-tokenIntrospectUrl";
  public static final String ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS = "additionalControllerTypeAnnotations";

  protected boolean controllerOnly = false;
  protected boolean useInterfaces = true;
  protected boolean useBeanValidation = false;
  protected boolean handleExceptions = false;
  protected boolean wrapCalls = false;
  protected boolean useSwaggerUI = true;
  protected boolean supportAsync = false;
  protected List<String> additionalControllerTypeAnnotations = new ArrayList<>();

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
    return "java-play-rest-server";
  }

  /**
   * Returns human-friendly help for the generator.  Provide the consumer with help
   * tips, parameters here
   * 
   * @return A string value for the help message
   */
  public String getHelp() {
    return "Generates a java-play-rest-server server library.";
  }

  public JavaPlayRestServerCodegen() {
    super();

    modifyFeatureSet(features -> features.includeDocumentationFeatures(DocumentationFeature.Readme));

    apiDocPath = "controllers";
    sourceFolder = "/";

    /**
     * Template Location.  This is the location which templates will be read from.  The generator
     * will use the resource stream to attempt to read the templates.
     */
    templateDir = "JavaPlayRestServer";

    additionalProperties.put("java8", true);
    additionalProperties.put(DATE_LIBRARY, "java8");
    additionalProperties.put("JACKSON", "true");
    additionalProperties.put("dateLibrary", "java8");

    //Custom options for this generator
    cliOptions.add(createBooleanCliWithDefault(CONTROLLER_ONLY, "Whether to generate only API interface stubs without the server files.", controllerOnly));
    cliOptions.add(createBooleanCliWithDefault(USE_BEANVALIDATION, "Use BeanValidation API annotations", useBeanValidation));
    cliOptions.add(createBooleanCliWithDefault(USE_INTERFACES, "Makes the controllerImp implements an interface to facilitate automatic completion when updating from version x to y of your spec", useInterfaces));
    cliOptions.add(createBooleanCliWithDefault(HANDLE_EXCEPTIONS, "Add a 'throw exception' to each controller function. Add also a custom error handler where you can put your custom logic", handleExceptions));
    cliOptions.add(createBooleanCliWithDefault(WRAP_CALLS, "Add a wrapper to each controller function to handle things like metrics, response modification, etc..", wrapCalls));
    cliOptions.add(createBooleanCliWithDefault(USE_SWAGGER_UI, "Add a route to /api which show your documentation in swagger-ui. Will also import needed dependencies", useSwaggerUI));
    cliOptions.add(createBooleanCliWithDefault(SUPPORT_ASYNC, "Support Async operations", supportAsync));
    cliOptions.add(CliOption.newString(ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS, "Additional annotations for controller type(class level annotations)"));

    // May be removed in the future
    customInit();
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

    if (additionalProperties.containsKey(SUPPORT_ASYNC)) {
      this.setSupportAsync(convertPropertyToBoolean(SUPPORT_ASYNC));
    }
    writePropertyBack(SUPPORT_ASYNC, supportAsync);

    /**
     * Add our flags
     */
    String derivedInvokerPackage;
    if (this.additionalProperties.containsKey("additionalControllerTypeAnnotations")) {
        derivedInvokerPackage = this.additionalProperties.get("additionalControllerTypeAnnotations").toString();
        this.setAdditionalControllerTypeAnnotations(Arrays.asList(derivedInvokerPackage.split(";")));
    }

    // Add properties to templtizable values
    /**
     * Additional Properties.  These values can be passed to the templates and
     * are available in models, apis, and supporting files
     */
    additionalProperties.put("apiVersion", apiVersion);

    if(!additionalProperties.containsKey("moduleName"))
      additionalProperties.put("moduleName", FilenameUtils.getBaseName(this.getInputSpec()));

    String moduleName = (String)additionalProperties.get("moduleName");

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

    //Conf folder
    supportingFiles.add(new SupportingFile("conf/logback.mustache",
            confFolder,
            "logback.xml"));

    supportingFiles.add(new SupportingFile("conf/routes.mustache",   // the input template or file
            confFolder,                                                       // the destination folder, relative `outputFolder`
            moduleName + ".routes"));                                  // the output file

    // App/Utils folder
    supportingFiles.add(new SupportingFile("openapiUtils.mustache",
            "openapitools",
            "OpenAPIUtils.java"));
    supportingFiles.add(new SupportingFile("securityApiUtils.mustache", "openapitools", "SecurityAPIUtils.java"));

    //App/Controllers
    supportingFiles.add(new SupportingFile("openapi.mustache",
            publicFolder,
            "openapi.json"));

    String apiFolder = Locale.ROOT + this.sourceFolder + File.separator + this.apiPackage().replace('.', File.separatorChar);
    supportingFiles.add(new SupportingFile("apiDocController.mustache",
            apiFolder,
            "ApiDocController.java"));
    supportingFiles.add(new SupportingFile("assetsController.mustache",
            apiFolder,
            "Assets.scala"));

    // Add OpenApiTools Utility class
    String utilsFolder = Locale.ROOT + this.sourceFolder + File.separator + "openapitools";
    supportingFiles.add(new SupportingFile("javaResponse.mustache",
            utilsFolder,
            "JavaResponse.java"));

    supportingFiles.add(new SupportingFile("exceptions" + File.separator + "restException.mustache",
            utilsFolder,
            "RestException.java"));

    supportingFiles.add(new SupportingFile("utils" + File.separator + "customBodyParser.mustache",
        utilsFolder,
        "CustomBodyParser.java"));

    importMapping.put("InputStream", "java.io.InputStream");
    typeMapping.put("file", "InputStream");

    customProcessOpts();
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

  /**
   * Default x-restrict is formatted as follow :
   * x-restrict:
   *  roles:
   *   - R1
   *   - R2
   *  capabilities:
   *   - C1
   *   - C2
   *
   *   Check should be : Any(Role) AND Any(Capability)
   *
   *  Thus, to be compliant with Deadbolt syntax, we are going to transform this input to :
   *   groups:
   *   - {
   *       "role" : R1,
   *       "capability" : C1
   *   }
   *   - {
   *       "role" : R1,
   *       "capability" : C2
   *   }
   *   - {
   *       "role" : R2,
   *       "capability" : C1
   *   }
   *   - {
   *       "role" : R2,
   *       "capability" : C2
   *   }
   *
   */
  private void reformatRestrictExtension(Object xRestrict)
  {
    if (Objects.isNull(xRestrict))
    {
      return;
    }

    if (!(xRestrict instanceof Map))
    {
      throw new IllegalArgumentException("x-restrict should be a map with at least one field in 'roles' and 'capabilities'");
    }

    Map<String, Object> xRestrictMap = (Map<String, Object>) xRestrict;

    Object restrictRoles = xRestrictMap.get("roles");
    Object restrictCapabilities = xRestrictMap.get("capabilities");

    if (Objects.isNull(restrictRoles) && Objects.isNull(restrictCapabilities))
    {
      throw new IllegalArgumentException("x-restrict should be a map with at least one field in 'roles' and 'capabilities'");
    }

    if (Objects.isNull(restrictRoles))
    {
      restrictRoles = new ArrayList<>();
    }

    if (Objects.isNull(restrictCapabilities))
    {
      restrictCapabilities = new ArrayList<>();
    }

    if (!(restrictRoles instanceof List))
    {
      throw new IllegalArgumentException("x-restrict : roles should be a list of string");
    }
    if (!(restrictCapabilities instanceof List))
    {
      throw new IllegalArgumentException("x-restrict : capabilities should be a list of string");
    }

    List<String> restrictRolesList = (List<String>) restrictRoles;
    List<String> restrictCapabilitiesList = (List<String>) restrictCapabilities;

    List<Map<String, String>> result = new ArrayList<>();

    if (!restrictRolesList.isEmpty() && !restrictCapabilitiesList.isEmpty())
    {
      result = restrictRolesList.stream()
              .flatMap(role -> restrictCapabilitiesList.stream()
                      .map(capability -> {
                        Map<String, String> group = new HashMap<>();
                        group.put("role", role);
                        group.put("capability", capability);
                        return group;
                      }))
              .collect(Collectors.toList());
    }
    else if (!restrictRolesList.isEmpty()) {
      result = restrictRolesList.stream()
              .map(role -> {
                  Map<String, String> group = new HashMap<>();
                  group.put("role", role);
                  return group;
              }).collect(Collectors.toList());
    }
    else if (!restrictCapabilitiesList.isEmpty()) {
      result = restrictCapabilitiesList.stream()
              .map(capability -> {
                  Map<String, String> group = new HashMap<>();
                  group.put("capability", capability);
                  return group;
              }).collect(Collectors.toList());
    }

    xRestrictMap.put("groups", result);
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

  public void setSupportAsync(boolean supportAsync) {
    this.supportAsync = supportAsync;
  }

  public void setAdditionalControllerTypeAnnotations(List<String> additionalControllerTypeAnnotations) {
      this.additionalControllerTypeAnnotations = additionalControllerTypeAnnotations;
  }

  @Override
  public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
    super.postProcessOperationsWithModels(objs, allModels);

    if (!this.additionalControllerTypeAnnotations.isEmpty()) {
      objs.put(ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS, this.additionalControllerTypeAnnotations);
    }

    OperationMap operations = objs.getOperations();

    if (operations != null) {
      List<CodegenOperation> ops = operations.getOperation();
      for (CodegenOperation operation : ops) {

        /** Custom lCDP code to get an array of default value instead of one string **/
        /*for (CodegenParameter param : operation.allParams) {
          if (param.isArray && param.defaultValue) {
            param.defaultValue = param.defaultValue.split(",");
          }
        }*/

        for (CodegenParameter param : operation.allParams) {
          if (param.isFormParam && param.isFile) {
            param.dataType = "Http.MultipartFormData.FilePart<TemporaryFile>";
          }
        }

        for (CodegenParameter param : operation.formParams) {
          if (param.isFile) {
            param.dataType = "Http.MultipartFormData.FilePart<TemporaryFile>";
          }
        }

        Pattern pathVariableMatcher = Pattern.compile("\\{([^}]+)}");
        Matcher match = pathVariableMatcher.matcher(operation.path);
        while (match.find()) {
          String completeMatch = match.group();
          String replacement = ":" + camelize(match.group(1), LOWERCASE_FIRST_LETTER);
          operation.path = operation.path.replace(completeMatch, replacement);
        }

        if (operation.returnType != null) {
          if (operation.returnType.equals("Boolean")) {
            operation.vendorExtensions.put("x-missing-return-info-if-needed", "true");
          }
          if (operation.returnType.equals("BigDecimal")) {
            operation.vendorExtensions.put("x-missing-return-info-if-needed", "1.0");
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

      // Modify vendor extension restrict to be easier to process in mustache file
      for (CodegenOperation operation : ops) {
       reformatRestrictExtension(operation.vendorExtensions.get("x-restrict"));

       if (Objects.nonNull(operation.authMethods)) {
          // Propagate x-restrict to security
         // This will allow us to use x-restrict in bearer basic authentication
         Object xRestrict = operation.vendorExtensions.getOrDefault("x-restrict", null);
         if (Objects.nonNull(xRestrict)) {
           operation.authMethods.stream().forEach(authMethod -> {
             authMethod.vendorExtensions.putIfAbsent("x-restrict", xRestrict);
           });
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
    fixPathShadowing(objs);
    return super.postProcessSupportingFileData(objs);
  }


  @Override
  public List<CodegenSecurity> fromSecurity(Map<String, SecurityScheme> securitySchemeMap) {
    List<? extends CodegenSecurity> securities = super.fromSecurity(securitySchemeMap);
    List<CodegenSecurity> extendedSecurities = new ArrayList<>();

    for (CodegenSecurity codegenSecurity : securities) {
      ExtendedCodegenSecurity extendedCodegenSecurity = new ExtendedCodegenSecurity(codegenSecurity);
      Object jwksUrl = extendedCodegenSecurity.vendorExtensions.get(X_JWKS_URL);

      if (jwksUrl instanceof String) {
        extendedCodegenSecurity.jwksUrl = (String) jwksUrl;
      }

      Object tokenIntrospectUrl = extendedCodegenSecurity.vendorExtensions.get(X_TOKEN_INTROSPECT_URL);

      if (tokenIntrospectUrl instanceof String) {
        extendedCodegenSecurity.tokenIntrospectUrl = (String) tokenIntrospectUrl;
      }
      extendedSecurities.add(extendedCodegenSecurity);
    }

    return extendedSecurities.stream()
            .filter(security -> !security.name.equals(LCDP_API_KEY_NAME))
            .collect(Collectors.toList());
  }


  class ExtendedCodegenSecurity extends CodegenSecurity {
    public String jwksUrl;
    public String tokenIntrospectUrl;

    public ExtendedCodegenSecurity(CodegenSecurity cm) {
      super();

      this.name = cm.name;
      this.type = cm.type;
      this.scheme = cm.scheme;
      this.isBasic = cm.isBasic;
      this.isOAuth = cm.isOAuth;
      this.isApiKey = cm.isApiKey;
      this.isBasicBasic = cm.isBasicBasic;
      this.isBasicBearer = cm.isBasicBearer;
      this.isHttpSignature = cm.isHttpSignature;
      this.bearerFormat = cm.bearerFormat;
      this.vendorExtensions = new HashMap<String, Object>(cm.vendorExtensions);
      this.keyParamName = cm.keyParamName;
      this.isKeyInQuery = cm.isKeyInQuery;
      this.isKeyInHeader = cm.isKeyInHeader;
      this.isKeyInCookie = cm.isKeyInCookie;
      this.flow = cm.flow;
      this.authorizationUrl = cm.authorizationUrl;
      this.tokenUrl = cm.tokenUrl;
      this.refreshUrl = cm.refreshUrl;
      this.scopes = cm.scopes;
      this.isCode = cm.isCode;
      this.isPassword = cm.isPassword;
      this.isApplication = cm.isApplication;
      this.isImplicit = cm.isImplicit;
    }

    @Override
    public CodegenSecurity filterByScopeNames(List<String> filterScopes) {
      CodegenSecurity codegenSecurity = super.filterByScopeNames(filterScopes);
      ExtendedCodegenSecurity extendedCodegenSecurity =  new ExtendedCodegenSecurity(codegenSecurity);
      extendedCodegenSecurity.jwksUrl = this.jwksUrl;
      extendedCodegenSecurity.tokenIntrospectUrl = this.tokenIntrospectUrl;
      return extendedCodegenSecurity;
    }

    @Override
    public boolean equals(Object o) {
      if (o == null) {
        return false;
      }

      if (this.getClass() != o.getClass()) {
        return false;
      }

      boolean result = super.equals(o);
      JavaPlayRestServerCodegen.ExtendedCodegenSecurity that = (JavaPlayRestServerCodegen.ExtendedCodegenSecurity) o;
      return result &&
              Objects.equals(jwksUrl, that.jwksUrl) &&
              Objects.equals(tokenIntrospectUrl, that.tokenIntrospectUrl);

    }

    @Override
    public int hashCode() {
      int superHash = super.hashCode();
      return Objects.hash(superHash, tokenIntrospectUrl, jwksUrl);
    }

    @Override
    public String toString() {
      String superString = super.toString();
      final StringBuilder sb = new StringBuilder(superString);
      sb.append(", jwksUrl='").append(jwksUrl).append('\'');
      sb.append(", tokenIntrospectUrl='").append(tokenIntrospectUrl).append('\'');
      return sb.toString();
    }

  }

  private void fixPathShadowing(Map<String, Object> objs)
  {
    // FIRST STEP : Sort APIs by tag order from openapi yaml
    OpenAPI openAPI = (OpenAPI) objs.get("openAPI");

    List<Tag> tags = Optional.ofNullable(openAPI.getTags())
            .orElse(Collections.EMPTY_LIST);

    // We should lower the tags as we are going to match lower operations "basename"
    List<String> orderedTags = tags.stream().map(t -> t.getName().toLowerCase()).collect(Collectors.toList());

    Map<String, Object> apiInfo = (Map<String, Object>) objs.get("apiInfo");
    List<HashMap<String, Object>> apiList = (List<HashMap<String, Object>>) apiInfo.get("apis");

    Collections.sort(apiList, new Comparator<HashMap<String, Object>>() {
      @Override
      public int compare(HashMap<String, Object> api1, HashMap<String, Object> api2) {
         // Operation "basename" should be lowered as it may be camelcased
         Integer indexOfApi1 = Optional.ofNullable(api1.get("baseName"))
           .map(baseName -> orderedTags.indexOf(baseName.toString().toLowerCase()))
           .orElse(-1);
         Integer indexOfApi2 = Optional.ofNullable(api2.get("baseName"))
           .map(baseName -> orderedTags.indexOf(baseName.toString().toLowerCase()))
           .orElse(-1);
        return Integer.compare(indexOfApi1, indexOfApi2);
      }
    });

    // SECOND STEP : Sort OPERATIONS in APIs according to path parameters
    // Sorted operations with static operations before the dynamic one
    for (HashMap<String, Object> api : apiList) {
        HashMap<String, Object> operations = (HashMap<String, Object>) api.get("operations");
        List<CodegenOperation> operationList = (List<CodegenOperation>) operations.get("operation");

        // Sort operations to avoid static routes shadowing
        // ref: https://github.com/nikic/FastRoute/blob/master/src/DataGenerator/RegexBasedAbstract.php#L92-L101
        Collections.sort(operationList, new Comparator<CodegenOperation>() {
            @Override
            public int compare(CodegenOperation one, CodegenOperation another) {
              // Test equality first
              if (one.path.equals(another.path))
              {
                return 0;
              }

              // First, check if path one is contained in path two
              if (one.path.contains(another.path))
              {
                // Contained path should appear first
                return -1;
              }

              // Check the reverse contain path
              if (another.path.contains(one.path))
              {
                return 1;
              }

              // This should work as variables in path parameter are preceded with ':' and ':' is after classic letters
              return one.path.compareTo(another.path);
              // Another solution is to compare using haspathparams but it is less secured
                /*if (one.getHasPathParams() && !another.getHasPathParams()) return 1;
                if (!one.getHasPathParams() && another.getHasPathParams()) return -1;
                return 0;*/
            }
        }.reversed()); // ATTENTION : WE HAVE REVERSED HERE
    }
  }

  /** IMPORTANT NOTE : WAITING FOR https://github.com/OpenAPITools/openapi-generator/issues/15#issuecomment-607852463
   * I INSPIRE MYSELF FROM https://github.com/mmalygin/openapi-generator/commit/3303da5e39dcd2d5b5812ef73452ded0b9d413b8
   * IN ORDER TO MAKE ONEOF WORKING. PLEASE REMOVE THE FOLLOWING WHEN ALL WILL BE AVAILABLE FOR SPRING
   * HERE ARE THE MUSTACHE TO DELETE/ROLLBACK WHEN DELETING THIS PATCH :
   * - model.mustache (rollback)
   * - oneof_interface.mustache (delete)
   * - pojo.mustache (rollback)
   * - typeInfoAnnotation.mustache (rollback)
   * - xmlAnnotation.mustache (delete)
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
      this.modelTemplateFiles.put("model.mustache", ".java");

      if(additionalProperties.containsKey(USE_ONEOF_INTERFACES)) {
          useOneOfInterfaces = Boolean.valueOf(additionalProperties.get(USE_ONEOF_INTERFACES).toString());
          addOneOfInterfaceImports = useOneOfInterfaces;
      }
  }

    /** ALL CODE AFTER THIS LINE SHOULD BE REMOVED WHEN THIS ISSUE IS FIXED : https://github.com/OpenAPITools/openapi-generator/issues/5852 **/
  /*public static <T> Predicate<T> distinctByKey(
    Function<? super T, ?> keyExtractor) {

    Map<Object, Boolean> seen = new ConcurrentHashMap<>();
    return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
  }

  @Override
  public Map<String, ModelsMap> postProcessAllModels(Map<String, ModelsMap> objs) {
    objs = super.postProcessAllModels(objs);

    if (this.useOneOfInterfaces) {
      for (Map.Entry modelsEntry : objs.entrySet()) {
        Map<String, Object> modelsAttrs = (Map<String, Object>) modelsEntry.getValue();
        List<Object> models = (List<Object>) modelsAttrs.get("models");
        for (Object _mo : models) {
          Map<String, Object> mo = (Map<String, Object>) _mo;
          CodegenModel cm = (CodegenModel) mo.get("model");
          if (cm.getVendorExtensions().containsKey("implements"))
          {
            if (cm.vars.size() > 0) {
              // Filter duplicate
              cm.vars = cm.vars.stream()
                      .filter(distinctByKey(codegenProperty -> codegenProperty.baseName))
                      .collect(Collectors.toList());

              // Re-compute hasMore flag
              CodegenProperty last = cm.vars.remove(cm.vars.size() - 1);
              last.hasMore = false;
              cm.vars.stream().map(codegenProperty -> codegenProperty.hasMore=true);
              cm.vars.add(last);
              cm.hasVars = true;
            }
          }
        }
      }
    }

    return objs;
  }*/
}