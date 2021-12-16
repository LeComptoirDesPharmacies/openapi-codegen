package fr.lcdp.codegen;

import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonLegacyClientCodegen;

import java.io.File;
import java.util.Objects;

/**
 * Important note : You should use org.openapitools.codegen.languages.PythonClientCodegen
 * when #6569 will be merged again in python codegen. (See : https://github.com/OpenAPITools/openapi-generator/issues/9993#issuecomment-884802472)
 */
public class PythonRestClientCodegen extends PythonLegacyClientCodegen {

    public static final String API_DOC_PATH= "apiDocPath";
    public static final String MODEL_DOC_PATH= "modelDocPath";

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

    public void preProcessOpts() {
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

        // move configuration.mustache and add configuration builder
        this.removeSupportingFile("configuration.mustache");
        this.supportingFiles.add(new SupportingFile("lcdp/configuration.mustache", this.packagePath(), "configuration.py"));
        this.supportingFiles.add(new SupportingFile("lcdp/configuration_builder.mustache", this.packagePath(), "configuration_builder.py"));

        // api client utils
        supportingFiles.add(new SupportingFile("lcdp/api_client_utils.mustache", this.packagePath(), "api_client_utils.py"));

        // Fix init.py
        this.removeSupportingFile("__init__model.mustache");
        supportingFiles.add(new SupportingFile("__init__model.mustache", packageToPath(this.modelPackage), "__init__.py"));
        this.removeSupportingFile("__init__api.mustache");
        this.supportingFiles.add(new SupportingFile("__init__api.mustache", packageToPath(this.apiPackage), "__init__.py"));

        // Hotfix :
        this.additionalProperties.put("apiPackage", this.apiPackage);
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

    @Override
    public String toRegularExpression(String pattern) {
        pattern = super.toRegularExpression(pattern);

        if (StringUtils.isEmpty(pattern)) {
            return pattern;
        } else {
            // Default method to not replace '"' with '\"' which is required for ECMA 262 -> Python
            return pattern.replaceAll("\"", "\\\\\"");
        }
    }
}
