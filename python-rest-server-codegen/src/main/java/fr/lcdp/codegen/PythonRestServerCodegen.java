package fr.lcdp.codegen;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.PythonFlaskConnexionServerCodegen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class PythonRestServerCodegen extends PythonFlaskConnexionServerCodegen {

    private static final Logger LOGGER = LoggerFactory.getLogger(PythonRestServerCodegen.class);

    public static final String PACKAGE_NAME_PREFIX = "packageNamePrefix";

    /**
     * Constructor
     */
    public PythonRestServerCodegen(){
        super();

        apiTemplateFiles.clear();
        modelTemplateFiles.clear();
        supportingFiles.clear();

        LOGGER.info("Start PythonRestServerCodegen");

        apiTemplateFiles.put("newController.mustache", ".py");
        modelTemplateFiles.put("newModel.mustache", ".py");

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


    public String getPackageNamePrefix(){
        return (String) additionalProperties.get(PACKAGE_NAME_PREFIX);
    }

    @Override
    protected void addSupportingFiles() {
        supportingFiles.add(new SupportingFile("context.mustache", packagePath(), "context.py"));
        supportingFiles.add(new SupportingFile("new_encoder.mustache", packagePath(), "encoder.py"));
        supportingFiles.add(new SupportingFile("new_util.mustache", packagePath(), "util.py"));
        supportingFiles.add(new SupportingFile("new_security_controller_.mustache", packagePath() + File.separatorChar + packageToPath(controllerPackage), "security_controller_.py"));
        supportingFiles.add(new SupportingFile("new_base_model_.mustache", packagePath() + File.separatorChar + packageToPath(modelPackage), "base_model_.py"));
        supportingFiles.add(new SupportingFile("new_openapi.mustache", packagePath() + File.separatorChar + "openapi", getModuleName() + ".yaml"));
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

        // Remove API test templates
        apiTestTemplateFiles.clear();

        // Assign package prefix for imports
        additionalProperties.put(PACKAGE_NAME_PREFIX, "api.server");

        // Get module name and assign it
        if(!additionalProperties.containsKey("moduleName"))
            additionalProperties.put("moduleName", getModuleName());

        // Remove useless files
        this.removeSupportingFile("openapi.mustache");
        this.removeSupportingFile("__main__.mustache");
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
