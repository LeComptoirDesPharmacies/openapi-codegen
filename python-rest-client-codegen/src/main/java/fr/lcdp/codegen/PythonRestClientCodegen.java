package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Schema;
import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonClientCodegen;
import org.openapitools.codegen.utils.ModelUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class PythonRestClientCodegen extends PythonClientCodegen {

    private final Logger LOGGER = LoggerFactory.getLogger(PythonRestClientCodegen.class);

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
    }

    /**
     * checks if the data should be classified as "string" in enum
     * e.g. double in C# needs to be double-quoted (e.g. "2.8") by treating it as a string
     * In the future, we may rename this function to "isEnumString"
     *
     * @param dataType data type
     * @return true if it's a enum string
     */
    @Override
    public boolean isDataTypeString(String dataType) {
        return "str".equals(dataType);
    }
}
