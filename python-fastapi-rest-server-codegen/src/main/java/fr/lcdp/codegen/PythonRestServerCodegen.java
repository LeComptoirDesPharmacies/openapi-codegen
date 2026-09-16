package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.Schema;
import org.apache.commons.lang3.StringUtils;
import org.openapitools.codegen.CodegenConstants;
import org.openapitools.codegen.CodegenOperation;
import org.openapitools.codegen.CodegenParameter;
import org.openapitools.codegen.CodegenProperty;
import org.openapitools.codegen.CodegenResponse;
import org.openapitools.codegen.CodegenType;
import org.openapitools.codegen.SupportingFile;
import org.openapitools.codegen.languages.PythonFastAPIServerCodegen;
import org.openapitools.codegen.model.ModelMap;
import org.openapitools.codegen.model.OperationsMap;
import org.openapitools.codegen.utils.ModelUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.List;

public class PythonRestServerCodegen extends PythonFastAPIServerCodegen {

    private static final Logger LOGGER = LoggerFactory.getLogger(PythonRestServerCodegen.class);

    public static final String COMMON_PACKAGE_NAME = "commonPackageName";

    /**
     * Shim of the option proposed upstream (fork branch
     * https://github.com/LeComptoirDesPharmacies/openapi-generator/tree/feat/fastapi-external-implementation-package):
     * when true, fastapiImplementationPackage is a fully qualified package that already exists outside the generated
     * one (our api.provide.impl.* tree). It is imported as-is instead of being prefixed with packageName (upstream
     * behaviour since 7.13.0, #20970), and its __init__.py is not generated. To be removed, along with the handling in
     * processOpts, once the upstream option ships.
     */
    public static final String USE_EXTERNAL_IMPLEMENTATION_PACKAGE = "useExternalImplementationPackage";

    private static final String BASE_CLASS_SUFFIX = "base";

    private String commonPackage = "common";

    private boolean useExternalImplementationPackage = false;

    /**
     * Constructor
     */
    public PythonRestServerCodegen(){
        super();

        // Do not add 'src' as source folder in the tree
        additionalProperties.put("sourceFolder", ".");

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
        return "python-fastapi-rest-server-codegen";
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
        // The upstream processOpts prefixes the value with packageName: keep the user value aside
        final Object externalImplementationPackage = additionalProperties.get(CodegenConstants.FASTAPI_IMPLEMENTATION_PACKAGE);
        if (additionalProperties.containsKey(USE_EXTERNAL_IMPLEMENTATION_PACKAGE)) {
            useExternalImplementationPackage = convertPropertyToBooleanAndWriteBack(USE_EXTERNAL_IMPLEMENTATION_PACKAGE);
        }

        super.processOpts();

        if (useExternalImplementationPackage) {
            // Imported as-is by api.mustache
            additionalProperties.put(CodegenConstants.FASTAPI_IMPLEMENTATION_PACKAGE, externalImplementationPackage);
            // The package belongs to the application: nothing to generate in it
            supportingFiles.removeIf(supportingFile ->
                supportingFile.getTemplateFile().equals("__init__.mustache")
                        &&
                supportingFile.getFolder().equals(StringUtils.substringAfter(apiImplFileFolder(), outputFolder))
            );
        }

        if (additionalProperties.containsKey(COMMON_PACKAGE_NAME)) {
            commonPackage = (String) additionalProperties.get(COMMON_PACKAGE_NAME);
        }

        supportingFiles.add(new SupportingFile("python-fastapi-rest-server/health.mustache", StringUtils.substringAfter(commonPackageFileFolder(), outputFolder), "health.py"));

        this.removeSupportingFile("security_api.mustache");
        supportingFiles.add(new SupportingFile("python-fastapi-rest-server/security_api.mustache", StringUtils.substringAfter(packageFileFolder(), outputFolder), "security_api.py"));
        supportingFiles.add(new SupportingFile("python-fastapi-rest-server/token.mustache", StringUtils.substringAfter(packageFileFolder(), outputFolder), "token.py"));
        supportingFiles.add(new SupportingFile("python-fastapi-rest-server/context.mustache", StringUtils.substringAfter(packageFileFolder(), outputFolder), "context.py"));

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


        // Remove API test templates
        apiTestTemplateFiles.clear();
        modelTestTemplateFiles.clear();

        apiTemplateFiles.remove("api.mustache");
        apiTemplateFiles.put("python-fastapi-rest-server/api.mustache", ".py");

        apiTemplateFiles.remove("base_api.mustache");
        apiTemplateFiles.put("python-fastapi-rest-server/base_api.mustache", "_".concat(BASE_CLASS_SUFFIX).concat(".py"));

        modelTemplateFiles.remove("model.mustache");
        modelTemplateFiles.put("python-fastapi-rest-server/model.mustache", ".py");
    }

    private void removeSupportingFile(String templateName)
    {
        supportingFiles.removeIf(supportingFile -> {
            return supportingFile.getTemplateFile().equals(templateName);
        });
    }

    public String commonPackageFileFolder() {
        return String.join(File.separator, new String[]{outputFolder, sourceFolder, commonPackage.replace('.', File.separatorChar)});
    }

    public String packageFileFolder() {
        return String.join(File.separator, new String[]{outputFolder, sourceFolder, packageName.replace('.', File.separatorChar)});
    }



    /**
     * Path, query, header and cookie values always arrive as strings on the wire. Since openapi-generator 7.10
     * (#19830) they are typed with the pydantic strict types meant for JSON bodies (StrictInt, Field(strict=True)),
     * which refuse the string coercion and make FastAPI answer 422 on e.g. ?p=12 (upstream #21905). Fixed upstream by
     * #24793, released after 7.25.0: until the bump to that release, fall back to the coercible dataType for those
     * parameters, which is what the 7.8 template generated. Body params keep the strict typing.
     */
    @Override
    public OperationsMap postProcessOperationsWithModels(OperationsMap objs, List<ModelMap> allModels) {
        OperationsMap result = super.postProcessOperationsWithModels(objs, allModels);

        for (CodegenOperation operation : result.getOperations().getOperation()) {
            for (CodegenParameter parameter : operation.allParams) {
                if (parameter.isQueryParam || parameter.isPathParam || parameter.isHeaderParam || parameter.isCookieParam) {
                    parameter.vendorExtensions.put("x-py-typing", parameter.dataType);
                }
            }
        }

        return result;
    }

    @Override
    public void postProcessResponseWithProperty(CodegenResponse response, CodegenProperty property) {
        /**
         * LDS-3925 : By default nullable response is not taken into account resulting in missing Optional.
         * If response is nullable, then wrap in optional
         */
        if (property.isNullable) {
            property.setDataType("Optional[" + property.getDataType() + "]");
            response.setDataType("Optional[" + response.getDataType() + "]");
        }
    }
}
