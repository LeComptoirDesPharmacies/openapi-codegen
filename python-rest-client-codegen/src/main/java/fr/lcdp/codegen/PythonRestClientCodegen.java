package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonLegacyClientCodegen;

import java.io.File;

/**
 * Important note : You should use org.openapitools.codegen.languages.PythonClientCodegen
 * when #6569 will be merged again in python codegen. (See : https://github.com/OpenAPITools/openapi-generator/issues/9993#issuecomment-884802472)
 */
public class PythonRestClientCodegen extends PythonLegacyClientCodegen {

    private String configPackage;

    /**
     * Constructor
     */
    public PythonRestClientCodegen(){
        super();
        this.apiPackage = "clients";
        this.configPackage = "configuration";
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

        // remove unused files
        this.removeSupportingFile("gitlab-ci.mustache");
        this.removeSupportingFile("README_onlypackage.mustache");
        this.removeSupportingFile("tox.mustache");
        this.removeSupportingFile("git_push.sh.mustache");
        this.removeSupportingFile("gitignore.mustache");
        this.removeSupportingFile("travis.mustache");
        this.removeSupportingFile("gitlab-ci.mustache");
        this.removeSupportingFile("model_doc.mustache");
        this.removeSupportingFile("api_doc.mustache");

        // Change configuration.mustache
        this.removeSupportingFile("configuration.mustache");
        this.supportingFiles.add(new SupportingFile("configuration.mustache", this.packagePath() + File.separatorChar + this.configPackage, "configuration.py"));
        this.supportingFiles.add(new SupportingFile("lcdp/configuration_builder.mustache", packagePath(), "configuration_builder.py"));

        // Fix init.py
        this.removeSupportingFile("__init__model.mustache");
        supportingFiles.add(new SupportingFile("__init__model.mustache", packageToPath(this.modelPackage), "__init__.py"));
        this.removeSupportingFile("__init__api.mustache");
        this.supportingFiles.add(new SupportingFile("__init__api.mustache", packageToPath(this.apiPackage), "__init__.py"));
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }

    private static String packageToPath(String pkg) {
        return pkg.replace(".", File.separator);
    }
}
