import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
//import org.openapitools.codegen.MockDefaultGenerator;
import org.junit.Test;
import org.openapitools.codegen.config.CodegenConfigurator;
import org.apache.commons.io.DirectoryWalker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RunWith(Parameterized.class)
public class ReactRestClientCodegenTest {
    @Parameterized.Parameters(name = "{index} : {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"test/resources/petStore", "petstore"},
                {"test/resources/codeWithInheritance", "openapi"},
                {"test/resources/enumPathParam", "openapi"},
                {"test/resources/simpleCode", "openapi"},
                {"test/resources/apiKey", "openapi"},
                {"test/resources/arrayOfReferencedEnum", "openapi"},
                {"test/resources/multipleOneOfWithDiscriminator", "openapi"},
                {"test/resources/nullableRef", "openapi"},
                {"test/resources/oneOfWithDiscriminator", "openapi"},
                {"test/resources/orderedTags", "openapi"},
                {"test/resources/xRestrict", "openapi"},
                {"test/resources/productApi", "product"},
                {"test/resources/assemblyApi", "assembly"},
                {"test/resources/auth", "auth"},
        });
    }

    private final String filePath;
    private final String yamlName;

    public ReactRestClientCodegenTest(String filePath, String yamlName) {
        this.filePath = filePath;
        this.yamlName = yamlName;
    }

    @Test
    public void generateCodegen() throws IOException
    {
        System.out.println("\n\n");
        System.out.println("API " + this.yamlName+".yaml");
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("npmName", "openApiClient");

        Path inputPath = FileSystems.getDefault().getPath(".")
                .toAbsolutePath()
                .getParent()
                .getParent()
                .toAbsolutePath();

        boolean setupTestResults = true;
        if (setupTestResults) {
            outputPath = FileSystems.getDefault().getPath(".")
                    .toAbsolutePath()
                    .getParent()
                    .resolve("src/" + this.filePath);
        }

        System.out.println("Input: " + inputPath.toString()+"/"+this.filePath+"/"+this.yamlName+".yaml");
        System.out.println("Output: " + outputPath.toString().replace("\\", "/"));

        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("react-rest-client")
                .setAdditionalProperties(properties)
                .setInputSpec(inputPath.toString()+"/"+this.filePath+"/"+this.yamlName+".yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/"+this.filePath);
        Files.createDirectories(expectedContent);
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }

}
