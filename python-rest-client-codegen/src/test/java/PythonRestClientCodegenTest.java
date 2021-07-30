import org.junit.Assert;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
import org.junit.Test;
import org.openapitools.codegen.config.CodegenConfigurator;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class PythonRestClientCodegenTest {
    @Test
    public void generateOneOfWithDiscriminator() throws IOException
    {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("python-rest-client-codegen")
                .setApiPackage("controllers")
                .setModelPackage("models")
                .setPackageName("api.consume.gen.auth")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/oneOfWithDiscriminator/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/test/resources/oneOfWithDiscriminator/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }


    @Test
    public void generateSimpleCode() throws IOException
    {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("python-rest-client-codegen")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/simpleCode/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/test/resources/simpleCode/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }

    @Test
    public void generatePetStore() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("python-rest-client-codegen")
                .setApiPackage("controllers")
                .setModelPackage("models")
                .setPackageName("api.consume.gen.pets")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/petStore/input/petstore.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/test/resources/petStore/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }
}
