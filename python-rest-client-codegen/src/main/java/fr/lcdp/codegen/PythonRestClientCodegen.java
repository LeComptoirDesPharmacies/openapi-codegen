package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonClientCodegen;

public class PythonRestClientCodegen extends PythonClientCodegen {
    /**
     * Constructor
     */
    public PythonRestClientCodegen(){
        super();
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
        return "python-rest-client-codegen";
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
        // Remove API test templates
        this.modelTemplateFiles.clear();
        this.modelTestTemplateFiles.clear();
        // remove unused files
        this.removeSupportingFile("model.mustache");
        this.removeSupportingFile("model_test.mustache");
        this.removeSupportingFile("__init__model.mustache");
        this.removeSupportingFile("gitignore.mustache");
        this.removeSupportingFile("git_push.sh.mustache");
        this.removeSupportingFile("gitlab-ci.mustache");
        this.removeSupportingFile("tox.mustache");
        this.removeSupportingFile("travis.mustache");
        // Change api_client.mustache file
        this.removeSupportingFile("api_client.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/api_client.mustache", packagePath(), "api_client.py"));
        // Change rest.mustache file
        this.removeSupportingFile("rest.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/rest.mustache", packagePath(), "rest.py"));
        //Change api file
        this.apiTemplateFiles.remove("api.mustache");
        this.apiTemplateFiles.put("lcdp/api.mustache", ".py");
        // Change __init__package.mustache file
        this.removeSupportingFile("__init__package.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/__init__package.mustache", packagePath(), "__init__.py"));
        // Change configuration.mustache
        this.removeSupportingFile("configuration.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/configuration.mustache", packagePath(), "configuration.py"));
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.templateFile.equals(templateName);
        });
    }
}
