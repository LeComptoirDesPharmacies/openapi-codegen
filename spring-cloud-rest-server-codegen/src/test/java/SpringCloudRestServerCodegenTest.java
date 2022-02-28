import org.junit.Assert;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.MockDefaultGenerator;
import org.junit.Test;
import org.openapitools.codegen.config.CodegenConfigurator;
import org.apache.commons.io.DirectoryWalker;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RunWith(Parameterized.class)
public class SpringCloudRestServerCodegenTest {

    @Parameterized.Parameters(name = "{index} : {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"src/test/resources/apiKey", "openapi"},
                {"src/test/resources/oneOfWithDiscriminator", "openapi"},
                {"src/test/resources/codeWithInheritance", "openapi"},
                {"src/test/resources/petStore", "petstore"},
                {"src/test/resources/simpleCode", "openapi"},
                {"src/test/resources/enumPathParam", "openapi"},
        });
    }


    private final String filePath;
    private final String yamlName;

    public SpringCloudRestServerCodegenTest(String filePath, String yamlName) {
        this.filePath = filePath;
        this.yamlName = yamlName;
    }

    @Test
    public void generateCodegen() throws IOException
    {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("spring-cloud-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec(this.filePath+"/input/"+this.yamlName+".yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get(this.filePath+"/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }
}
