import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
import org.junit.Test;
import org.openapitools.codegen.config.CodegenConfigurator;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RunWith(Parameterized.class)
public class PythonRestServerCodegenTest {
    /**
     * Configuration of ghost_package/codegen.py: generated code in api.provide.gen.<api>, implementations in the
     * sibling tree api.provide.impl.<api>.controllers, imported as-is by the generated apis.
     */
    private static final Map<String, Object> WRAPPER_PROPERTIES;
    static {
        Map<String, Object> properties = new HashMap<>();
        properties.put("packageName", "api.provide.gen.petstore");
        properties.put("fastapiImplementationPackage", "api.provide.impl.petstore.controllers");
        properties.put("useExternalImplementationPackage", true);
        properties.put("commonPackageName", "api.provide.gen.common");
        WRAPPER_PROPERTIES = Collections.unmodifiableMap(properties);
    }

    @Parameterized.Parameters(name = "{index} : {2}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"test/resources/petStore", "petstore", "test/resources/petStore", Collections.emptyMap()},
                {"test/resources/codeWithInheritance", "openapi", "test/resources/codeWithInheritance", Collections.emptyMap()},
                {"test/resources/enumPathParam", "openapi", "test/resources/enumPathParam", Collections.emptyMap()},
                {"test/resources/simpleCode", "openapi", "test/resources/simpleCode", Collections.emptyMap()},
                {"test/resources/apiKey", "openapi", "test/resources/apiKey", Collections.emptyMap()},
                {"test/resources/arrayOfReferencedEnum", "openapi", "test/resources/arrayOfReferencedEnum", Collections.emptyMap()},
                {"test/resources/multipleOneOfWithDiscriminator", "openapi", "test/resources/multipleOneOfWithDiscriminator", Collections.emptyMap()},
                {"test/resources/nullableRef", "openapi", "test/resources/nullableRef", Collections.emptyMap()},
                {"test/resources/oneOfWithDiscriminator", "openapi", "test/resources/oneOfWithDiscriminator", Collections.emptyMap()},
                {"test/resources/orderedTags", "openapi", "test/resources/orderedTags", Collections.emptyMap()},
                {"test/resources/xRestrict", "openapi", "test/resources/xRestrict", Collections.emptyMap()},
                {"test/resources/productApi", "product", "test/resources/productApi", Collections.emptyMap()},
                {"test/resources/petStore", "petstore", "test/resources/petStoreExternalImplPackage", WRAPPER_PROPERTIES},
        });
    }

    private final String specPath;
    private final String yamlName;
    private final String expectedPath;
    private final Map<String, Object> additionalProperties;

    public PythonRestServerCodegenTest(String specPath, String yamlName, String expectedPath, Map<String, Object> additionalProperties) {
        this.specPath = specPath;
        this.yamlName = yamlName;
        this.expectedPath = expectedPath;
        this.additionalProperties = additionalProperties;
    }

    @Test
    public void generateCodegen() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.putAll(this.additionalProperties);

        Path inputPath = FileSystems.getDefault().getPath(".")
                .toAbsolutePath()
                .getParent()
                .getParent()
                .toAbsolutePath();

        boolean setupTestResults = false;
        if (setupTestResults) {
            outputPath = FileSystems.getDefault().getPath(".")
                    .toAbsolutePath()
                    .getParent()
                    .resolve("src/" + this.expectedPath);
        }

        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("python-fastapi-rest-server-codegen")
                .setAdditionalProperties(properties)
                .setInputSpec(inputPath.toString()+"/"+this.specPath+"/"+this.yamlName+".yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));

        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/"+this.expectedPath);
        Files.createDirectories(expectedContent);
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }
}
