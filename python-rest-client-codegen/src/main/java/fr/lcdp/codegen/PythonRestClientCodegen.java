package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.ComposedSchema;
import io.swagger.v3.oas.models.media.Schema;
import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonClientCodegen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.Map;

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

    private boolean isValidPythonVarOrClassName(String name) {
        return name.matches("^[_a-zA-Z][_a-zA-Z0-9]*$");
    }

    /**
     * Convert OAS Property object to Codegen Property object
     * We have a custom version of this method to always set allowableValues.enumVars on all enum variables
     * Together with unaliasSchema this sets primitive types with validations as models
     * This method is used by fromResponse
     *
     * @param name name of the property
     * @param p    OAS property object
     * @return Codegen Property object
     */
    @Override
    public CodegenProperty fromProperty(String name, Schema p) {
        CodegenProperty cp = super.fromProperty(name, p);
        if (cp.isAnyType && cp.isNullable) {
            cp.isNullable = false;
        }
        if (cp.isNullable && cp.complexType == null) {
            cp.setIsNull(true);
            cp.isNullable = false;
            cp.setHasMultipleTypes(true);
        }
        postProcessPattern(cp.pattern, cp.vendorExtensions);
        // if we have a property that has a difficult name, either:
        // 1. name is reserved, like class int float
        // 2. name is invalid in python like '3rd' or 'Content-Type'
        // set cp.nameInSnakeCase to a value so we can tell that we are in this use case
        // we handle this in the schema templates
        // templates use its presence to handle these badly named variables / keys
        if ((isReservedWord(name) || !isValidPythonVarOrClassName(name)) && !name.equals(cp.name)) {
            cp.nameInSnakeCase = cp.name;
        } else {
            cp.nameInSnakeCase = null;
        }
        if (cp.isEnum) {
            updateCodegenPropertyEnum(cp);
        }
        Schema unaliasedSchema = unaliasSchema(p, importMapping);
        if (cp.isPrimitiveType && unaliasedSchema.get$ref() != null) {
            cp.complexType = cp.dataType;
        }
        setAdditionalPropsAndItemsVarNames(cp);
        return cp;
    }

    private void setAdditionalPropsAndItemsVarNames(IJsonSchemaValidationProperties item) {
        if (item.getAdditionalProperties() != null) {
            item.getAdditionalProperties().setBaseName("_additional_properties");
        }
        if (item.getItems() != null) {
            item.getItems().setBaseName("_items");
        }
    }

}
