package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonFlaskConnexionServerCodegen;

public class PythonRestServerCodegen extends PythonFlaskConnexionServerCodegen {
    /**
     * Constructor
     */
    public PythonRestServerCodegen(){
        super();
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
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.templateFile.equals(templateName);
        });
    }
}
