package fr.lcdp.codegen;

import io.swagger.v3.oas.models.security.SecurityScheme;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.CodegenModel;
import org.openapitools.codegen.CodegenSecurity;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
import org.openapitools.codegen.languages.PythonFastAPIServerCodegen;
import org.openapitools.codegen.languages.PythonFlaskConnexionServerCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.ModelsMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class PythonRestServerCodegen extends PythonFastAPIServerCodegen {

    private static final Logger LOGGER = LoggerFactory.getLogger(PythonRestServerCodegen.class);

    public static final String PACKAGE_NAME_IMPL = "packageNameImpl";

    public static final String COMMMON_PACKAGE_NAME = "commonPackageName";

    public static final String API_DOC_PATH= "apiDocPath";
    public static final String MODEL_DOC_PATH= "modelDocPath";

    public static final String TEST_PACKAGE = "testPackage";

    private static final String LCDP_API_KEY_NAME = "apiKeyAuth";

    /**
     * Constructor
     */
    public PythonRestServerCodegen(){
        super();

        // Do not add 'src' as source folder in the tree
        additionalProperties.put("sourceFolder", ".");

        LOGGER.info("Start PythonRestServerCodegen");
    }

    /**
     * Configures the type of generator.
     *
     * @return  the CodegenType for this generator
     * @see     org.openapitools.codegen.CodegenType
     */
    public CodegenType getTag() {
        return CodegenType.SERVER;
    }

    /**
     * Configures a friendly name for the generator.  This will be used by the generator
     * to select the library with the -g flag.
     *
     * @return the friendly name for the generator
     */
    public String getName() {
        return "python-fastApi-rest-server-codegen";
    }

    /**
     * Returns human-friendly help for the generator.  Provide the consumer with help
     * tips, parameters here
     *
     * @return A string value for the help message
     */
    public String getHelp() {
        return "Generates a python-lcdp-server.";
    }

    @Override
    public void processOpts() {
        super.processOpts();

        String commonPackage = String.join(File.separator, new String[]{sourceFolder, getCommonPackageName().replace('.', File.separatorChar)});
        supportingFiles.add(new SupportingFile("python-rest-server/health.mustache", commonPackage + File.separatorChar + "common", "health.py"));

        // Remove useless files
        this.removeSupportingFile("gitignore.mustache");
        this.removeSupportingFile(".flake8.mustache");
        this.removeSupportingFile("docker-compose.mustache");
        this.removeSupportingFile("openapi.mustache");
        this.removeSupportingFile("poetry.mustache");
        this.removeSupportingFile("requirements.mustache");
        this.removeSupportingFile("setup_cfg.mustache");
        this.removeSupportingFile("conftest.mustache");
        this.removeSupportingFile("Dockerfile.mustache");
        this.removeSupportingFile("pyproject_toml.mustache");
        this.removeSupportingFile("README.mustache");

        supportingFiles.removeIf(supportingFile ->
            supportingFile.getTemplateFile().equals("__init__.mustache")
                    &&
            supportingFile.getFolder().equals(StringUtils.substringAfter(apiImplFileFolder(), outputFolder))
        );

        // Remove API test templates
        apiTestTemplateFiles.clear();
        modelTestTemplateFiles.clear();

        //supportingFiles.add(new SupportingFile("python-rest-server/api.mustache", packagePath(), "health.py"));
        //this.removeSupportingFile("api.mustache");

        apiTemplateFiles.remove("api.mustache");
        apiTemplateFiles.put("python-rest-server/api.mustache", ".py");

    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }

    /*@Override
    public Map<String, ModelsMap> postProcessAllModels(Map<String, ModelsMap> objs) {
        Map<String, ModelsMap> processed = super.postProcessAllModels(objs);

        for (Map.Entry<String, ModelsMap> entry : processed.entrySet()) {

            for (ModelMap m : entry.getValue().getModels()) {
                CodegenModel model = m.getModel();

                Set<String> modelsToImport = (Set)model.getVendorExtensions().get("x-py-model-imports");
                if (Objects.nonNull(modelsToImport)) {
                    Set<String> correctedValue = modelsToImport.stream()
                            .map(value -> value.replace(packageName + ".models.", modelPackage))
                            .collect(Collectors.toSet());
                    model.getVendorExtensions().put("x-py-model-imports", correctedValue);
                }
            }
        }

        return processed;
    }*/

    public String getPackageNameImpl(){
        LOGGER.info("---------------------------------------------------");
        LOGGER.info("PACKAGE_NAME_IMPL: ");
        LOGGER.info("---------------------------------------------------");
        return (String) additionalProperties.get(PACKAGE_NAME_IMPL);
    }

    public String getCommonPackageName() {
        LOGGER.info("---------------------------------------------------");
        LOGGER.info("COMMMON_PACKAGE_NAME: ");
        LOGGER.info(COMMMON_PACKAGE_NAME);
        LOGGER.info("---------------------------------------------------");

        LOGGER.info("---------------------------------------------------");
        LOGGER.info("additionalProperties: ");
        for(int i=0; i < additionalProperties.size(); i++){

            LOGGER.info(i);
            LOGGER.info(additionalProperties[i]);
        }
        return (String) additionalProperties.get(COMMMON_PACKAGE_NAME);
    }

   /* @Override
    protected void addSupportingFiles() {

        // Fix model to_dict
        this.modelTemplateFiles.remove("model.mustache");
        this.modelTemplateFiles.put("python-rest-server/model.mustache", ".py");

        supportingFiles.add(new SupportingFile("python-rest-server/context.mustache", packagePath(), "context.py"));
        supportingFiles.add(new SupportingFile("python-rest-server/api_resolver.mustache", packagePath(), "api_resolver.py"));
        supportingFiles.add(new SupportingFile("python-rest-server/token.mustache", packagePath(), "token.py"));
        supportingFiles.add(new SupportingFile("python-rest-server/health.mustache", packagePath(), "health.py"));

        this.removeSupportingFile("security_controller_.mustache");
        supportingFiles.add(new SupportingFile("python-rest-server/security_controller_.mustache", packagePath() + File.separatorChar + packageToPath(controllerPackage), "security_controller_.py"));

        this.removeSupportingFile("openapi.mustache");
        supportingFiles.add(new SupportingFile("openapi.mustache", packagePath() + File.separatorChar + "openapi", getModuleName() + ".yaml"));
    }

    private static String packageToPath(String pkg) {
        return pkg.replace(".", File.separator);
    }

    private String getModuleName(){
        return FilenameUtils.getBaseName(this.getInputSpec());
    }


    @Override
    public void processOpts() {
        super.processOpts();

       // Remove useless files
        this.removeSupportingFile("__main__.mustache");
        this.removeSupportingFile("dockerignore.mustache");
        this.removeSupportingFile("gitignore.mustache");
        this.removeSupportingFile("Dockerfile.mustache");
        this.removeSupportingFile("README.mustache");
        this.removeSupportingFile("requirements.mustache");
        this.removeSupportingFile("setup.mustache");
        this.removeSupportingFile("test-requirements.mustache");
        this.removeSupportingFile("git_push.sh.mustache");
        this.removeSupportingFile("gitlab-ci.mustache");
        this.removeSupportingFile("tox.mustache");
        this.removeSupportingFile("travis.mustache");

        this.removeSupportingFile("docker-compose.yaml");

        // Remove API test templates
        apiTestTemplateFiles.clear();
    }


    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }

    @Override
    public String apiDocFileFolder() {
        return outputFolder + File.separator + this.additionalProperties.get(API_DOC_PATH);
    }

    @Override
    public String modelDocFileFolder() {
        return outputFolder + File.separator + this.additionalProperties.get(MODEL_DOC_PATH);
    }

    @Override
    public String toRegularExpression(String pattern) {
        pattern = super.toRegularExpression(pattern);

        if (StringUtils.isEmpty(pattern)) {
            return pattern;
        } else {
            // Default method to not replace '"' with '\"' which is required for ECMA 262 -> Python
            return pattern.replaceAll("\"", "\\\\\"");
        }
    }*/
}
