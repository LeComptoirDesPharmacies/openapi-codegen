package fr.lcdp.codegen;

import org.apache.commons.io.FilenameUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonFlaskConnexionServerCodegen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class PythonRestServerCodegen extends PythonFlaskConnexionServerCodegen {

    private static final Logger LOGGER = LoggerFactory.getLogger(PythonRestServerCodegen.class);

    /**
     * Constructor
     */
    public PythonRestServerCodegen(){
        super();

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
        return "python-rest-server-codegen";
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

        // Remove API test templates
        apiTestTemplateFiles.clear();

        // We remove the default controller.mustache and security_controller_ that is used
        this.apiTemplateFiles.remove("controller.mustache");
        this.apiTemplateFiles.remove("security_controller_.mustache");

        // Add new custom templates
        this.apiTemplateFiles.put("new_controller.mustache", ".py");
        this.apiTemplateFiles.put("new_security_controller.mustache", ".py");

        // Add file to manage token
        supportingFiles.add(new SupportingFile("token.mustache",
                "", this.additionalProperties.get(CodegenConstants.PACKAGE_NAME) + File.separator +  "token.py"));

        // Get module name and assign it
        if(!additionalProperties.containsKey("moduleName"))
            additionalProperties.put("moduleName", FilenameUtils.getBaseName(this.getInputSpec()));

        // Remove useless files
        this.removeSupportingFile("__init__model.mustache");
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
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.templateFile.equals(templateName);
        });
    }
}
