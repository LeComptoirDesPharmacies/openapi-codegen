package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonFastAPIServerCodegen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class PythonRestClientCodegen extends PythonFastAPIServerCodegen {

    private final Logger LOGGER = LoggerFactory.getLogger(PythonRestClientCodegen.class);

    public static final String PACKAGE_NAME_IMPL = "packageNameImpl";

    public static final String COMMMON_PACKAGE_NAME = "commonPackageName";

    public static final String API_DOC_PATH= "apiDocPath";
    public static final String MODEL_DOC_PATH= "modelDocPath";

    public static final String TEST_PACKAGE = "testPackage";

    private static final String LCDP_API_KEY_NAME = "apiKeyAuth";

    /**
     * Constructor
     */
    public PythonRestClientCodegen(){
        super();

        // Do not add 'src' as source folder in the tree
        additionalProperties.put("sourceFolder", ".");


        LOGGER.info("Start PythonRestClientCodegen");
    }
    /**
     * Configures the type of generator.
     *
     * @return  the CodegenType for this generator
     * @see     org.openapitools.codegen.CodegenType
     */
    public CodegenType getTag() {
        return CodegenType.CLIENT;
    }

    /**
     * Configures a friendly name for the generator.  This will be used by the generator
     * to select the library with the -g flag.
     *
     * @return the friendly name for the generator
     */
    public String getName() {
        return "python-fastApi-rest-client-codegen";
    }

    /**
     * Returns human-friendly help for the generator.  Provide the consumer with help
     * tips, parameters here
     *
     * @return A string value for the help message
     */
    public String getHelp() {
        return "Generates a python-lcdp-client.";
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
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }


    /*public void preProcessOpts() {
        // Doc package
        if (!this.additionalProperties.containsKey(API_DOC_PATH)) {
            this.additionalProperties.put(API_DOC_PATH, "/docs");
        }
        this.apiDocPath = this.additionalProperties.get(API_DOC_PATH).toString();

        if (!this.additionalProperties.containsKey(MODEL_DOC_PATH)) {
            this.additionalProperties.put(MODEL_DOC_PATH, "/docs");
        }
        this.modelDocPath = this.additionalProperties.get(MODEL_DOC_PATH).toString();
    }

    @Override
    public void processOpts() {
        this.preProcessOpts();

        super.processOpts();

        // remove unused files
        this.removeSupportingFile("gitlab-ci.mustache");

        this.removeSupportingFile("README_onlypackage.mustache");

        this.apiTemplateFiles.remove("api.mustache");
        this.apiTemplateFiles.put("lcdp/api.mustache", ".py");

        this.removeSupportingFile("api_client.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/api_client.mustache", this.packagePath(), "api_client.py"));

        // move configuration.mustache and add configuration builder
        this.supportingFiles.add(new SupportingFile("lcdp/configuration_builder.mustache", this.packagePath(), "configuration_builder.py"));

        // api client utils
        supportingFiles.add(new SupportingFile("lcdp/api_client_utils.mustache", this.packagePath(), "api_client_utils.py"));
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }*/
}
