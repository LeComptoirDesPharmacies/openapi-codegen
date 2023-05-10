package fr.lcdp.codegen;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.tags.Tag;
import org.apache.commons.io.FilenameUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.AbstractJavaCodegen;
import org.openapitools.codegen.languages.JavaPlayFrameworkCodegen;
import org.openapitools.codegen.languages.features.BeanValidationFeatures;
import org.openapitools.codegen.meta.features.DocumentationFeature;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.OperationMap;
import org.openapitools.codegen.model.OperationsMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.openapitools.codegen.utils.StringUtils.camelize;

import java.util.*;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.openapitools.codegen.utils.CamelizeOption.LOWERCASE_FIRST_LETTER;

public class JavaPlayRestServerCodegen extends JavaPlayFrameworkCodegen {

  private static final Logger LOGGER = LoggerFactory.getLogger(JavaPlayRestServerCodegen.class);

  public static final String USE_ONEOF_INTERFACES = "useOneOfInterfaces";

  protected List<String> additionalControllerTypeAnnotations = new ArrayList<>();
  public static final String ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS = "additionalControllerTypeAnnotations";

  protected String confFolder = "conf";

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
    useSwaggerUI = false;
    handleExceptions = false;
    wrapCalls = false;

    updateOption(CodegenConstants.SOURCE_FOLDER, this.getSourceFolder());

    /**
     * Template Location.  This is the location which templates will be read from.  The generator
     * will use the resource stream to attempt to read the templates.
     */
    templateDir = "JavaPlayRestServer";

    additionalProperties.put("java8", true);
    additionalProperties.put(DATE_LIBRARY, "java8");
    additionalProperties.put(JACKSON, true);

    /**
     * Enable normalizer
     */
    openapiNormalizer().put("REF_AS_PARENT_IN_ALLOF", "true");

    //Custom options for this generator
    cliOptions.add(CliOption.newString(ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS, "Additional annotations for controller type(class level annotations)"));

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
      cliOptions.add(CliOption.newBoolean(USE_ONEOF_INTERFACES, "Generate interfaces for OneOf types", useOneOfInterfaces));

      // Force use oneof interfaces for our generated code
      additionalProperties.put(USE_ONEOF_INTERFACES, true);
  }

  @Override
  public void processOpts() {
    super.processOpts();

    // Remvove unused files
    //Common files
    removeSuportingFile("application.mustache");
    removeSuportingFile("build.mustache");
    removeSuportingFile("buildproperties.mustache");
    removeSuportingFile("logback.mustache");
    removeSuportingFile("plugins.mustache");
    removeSuportingFile("routes.mustache");
    removeSuportingFile("securityApiUtils.mustache");
    removeSuportingFile("module.mustache");

    // Add properties to templtizable values
    /**
     * Additional Properties.  These values can be passed to the templates and
     * are available in models, apis, and supporting files
     */
    if(!additionalProperties.containsKey("moduleName"))
      additionalProperties.put("moduleName", FilenameUtils.getBaseName(this.getInputSpec()));

    if(additionalProperties.containsKey(USE_ONEOF_INTERFACES)) {
      useOneOfInterfaces = Boolean.valueOf(additionalProperties.get(USE_ONEOF_INTERFACES).toString());
      addOneOfInterfaceImports = useOneOfInterfaces;
    }

    /**
     * Add our flags
     */
    String derivedInvokerPackage;
    if (this.additionalProperties.containsKey("additionalControllerTypeAnnotations")) {
      derivedInvokerPackage = this.additionalProperties.get("additionalControllerTypeAnnotations").toString();
      this.setAdditionalControllerTypeAnnotations(Arrays.asList(derivedInvokerPackage.split(";")));
    }

    String moduleName = (String)additionalProperties.get("moduleName");

    //Conf folder
    supportingFiles.add(new SupportingFile("conf/logback.mustache",
            confFolder,
            "logback.xml"));

    supportingFiles.add(new SupportingFile("conf/routes.mustache",   // the input template or file
            confFolder,                                                       // the destination folder, relative `outputFolder`
            moduleName + ".routes"));                                  // the output file


    // Add OpenApiTools Utility class
    String utilsFolder = Locale.ROOT + this.sourceFolder + File.separator + "openapitools";
    supportingFiles.add(new SupportingFile( "javaResponse.mustache",
            utilsFolder,
            "JavaResponse.java"));

    supportingFiles.add(new SupportingFile("exceptions" + File.separator + "restException.mustache",
            utilsFolder,
            "RestException.java"));

    supportingFiles.add(new SupportingFile("utils" + File.separator + "customBodyParser.mustache",
            utilsFolder,
            "CustomBodyParser.java"));

    //App/Controllers
     String apiFolder = Locale.ROOT + this.sourceFolder + File.separator + this.apiPackage().replace('.', File.separatorChar);
    supportingFiles.add(new SupportingFile("assetsController.mustache",
            apiFolder,
            "Assets.scala"));

    // Remove imp
    this.apiTemplateFiles.remove("newApi.mustache");

    // Change conversion file
    /*this.apiTemplateFiles.remove("conversionBegin.mustache");
    this.apiTemplateFiles.put("jprs/conversionBegin.mustache", ".java");
    this.apiTemplateFiles.remove("conversionEnd.mustache");
    this.apiTemplateFiles.put("jprs/conversionEnd.mustache", ".java");
    this.apiTemplateFiles.remove("itemConversionBegin.mustache");
    this.apiTemplateFiles.put("jprs/itemConversionBegin.mustache", ".java");
    this.apiTemplateFiles.remove("itemConversionEnd.mustache");
    this.apiTemplateFiles.put("jprs/itemConversionEnd.mustache", ".java");*/

    // Change enumOuterClass file
    //this.apiTemplateFiles.remove("enumOuterClass.mustache");
    //this.apiTemplateFiles.put("jprs/enumOuterClass.mustache", ".java");

    // Change formParams file
    /*this.apiTemplateFiles.remove("formParams.mustache");
    this.apiTemplateFiles.put("jprs/formParams.mustache", ".java");

    // Change model file
    this.apiTemplateFiles.remove("model.mustache");
    this.apiTemplateFiles.put("jprs/model.mustache", ".java");*/

    // Change newApi file
   /* this.apiTemplateFiles.remove("newApiController.mustache");
    this.apiTemplateFiles.put("jprs/newApiController.mustache", ".java");
    this.apiTemplateFiles.remove("newApiInterface.mustache");
    this.apiTemplateFiles.put("jprs/newApiInterface.mustache", ".java");*/

    // Change openapiUtils file
    /*this.apiTemplateFiles.remove("openapiUtils.mustache");
    this.apiTemplateFiles.put("jprs/openapiUtils.mustache", ".java");

    // Change pathParams file
    this.apiTemplateFiles.remove("pathParams.mustache");
    this.apiTemplateFiles.put("jprs/pathParams.mustache", ".java");

    // Change pojo file
    this.apiTemplateFiles.remove("pojo.mustache");
    this.apiTemplateFiles.put("jprs/pojo.mustache", ".java");

    // Change responseToResult file
    this.apiTemplateFiles.remove("responseToResult.mustache");
    this.apiTemplateFiles.put("jprs/responseToResult.mustache", ".java");

    // Change typeInfoAnnotation file
    this.apiTemplateFiles.remove("typeInfoAnnotation.mustache");
    this.apiTemplateFiles.put("jprs/typeInfoAnnotation.mustache", ".java");*/
  }

  @Override
  public List<CodegenSecurity> fromSecurity(Map<String, SecurityScheme> securitySchemeMap) {
    List<CodegenSecurity> securities = super.fromSecurity(securitySchemeMap);

    return securities.stream()
            .filter(security -> !security.name.equals(LCDP_API_KEY_NAME))
            .collect(Collectors.toList());
  }

  @Override
  public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
    super.postProcessOperationsWithModels(objs, allModels);

    if (!this.additionalControllerTypeAnnotations.isEmpty()) {
      objs.put(ADDITIONAL_CONTROLLER_TYPE_ANNOTATIONS, this.additionalControllerTypeAnnotations);
    }

    Map<String, Object> operations = (Map<String, Object>) objs.get("operations");

    if (operations != null) {
      List<CodegenOperation> ops = (List<CodegenOperation>) operations.get("operation");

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

  @Override
  public Map<String, Object> postProcessSupportingFileData(Map<String, Object> objs) {
    fixPathShadowing(objs);
    return super.postProcessSupportingFileData(objs);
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

  private void removeSuportingFile(String templateName)
  {
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.getTemplateFile().equals(templateName);
    });
  }

  public void setAdditionalControllerTypeAnnotations(List<String> additionalControllerTypeAnnotations) {
    this.additionalControllerTypeAnnotations = additionalControllerTypeAnnotations;
  }


}