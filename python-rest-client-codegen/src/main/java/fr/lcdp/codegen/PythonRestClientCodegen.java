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
        this.removeSuportingFile("model.mustache");
        this.removeSuportingFile("model_test.mustache");
        this.removeSuportingFile("__init__model.mustache");
        this.removeSuportingFile("gitignore.mustache");
        this.removeSuportingFile("git_push.sh.mustache");
        this.removeSuportingFile("gitlab-ci.mustache");
        this.removeSuportingFile("tox.mustache");
        this.removeSuportingFile("travis.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/testapi.mustache", packagePath(), "testapi.py"));
        // Change api_client.mustache file
        this.removeSuportingFile("api_client.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/api_client.mustache", packagePath(), "api_client.py"));
        // Change rest.mustache file
        this.removeSuportingFile("rest.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/rest.mustache", packagePath(), "rest.py"));
        //Change api file
        this.apiTemplateFiles.remove("api.mustache");
        this.apiTemplateFiles.put("lcdp/api.mustache", ".py");
    }

    private void removeSuportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.templateFile.equals(templateName);
        });
    }
}
