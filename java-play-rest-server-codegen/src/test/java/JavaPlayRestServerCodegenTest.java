import org.junit.Assert;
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
import java.util.HashMap;
import java.util.Map;

public class JavaPlayRestServerCodegenTest {
    @Test
    public void generateSimpleCode() throws IOException
    {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("useOptional", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/simpleCode/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/simpleCode/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }

    @Test
    public void generateCodeWithInheritance() throws IOException
    {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/codeWithInheritance/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/codeWithInheritance/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));
    }

    @Test
    public void generatePetStore() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/petStore/input/petstore.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/petStore/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateOneOfWithDiscriminator() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/oneOfWithDiscriminator/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/oneOfWithDiscriminator/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateMultipleOneOfWithDiscriminator() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/multipleOneOfWithDiscriminator/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/multipleOneOfWithDiscriminator/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateArrayOfReferencedEnum() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/arrayOfReferencedEnum/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/arrayOfReferencedEnum/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateXRestrict() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/xRestrict/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/xRestrict/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateApiKey() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/apiKey/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/apiKey/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateBasicBearer() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/basicBearer/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/basicBearer/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateEnumPathParam() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/enumPathParam/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/enumPathParam/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateNullableRef() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/nullableRef/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/nullableRef/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }

    @Test
    public void generateOrderedTags() throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("additionalControllerTypeAnnotations", "@actions.ForwardHeader");
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("java-play-rest-server")
                .setAdditionalProperties(properties)
                .setInputSpec("src/test/resources/orderedTags/input/openapi.yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));
        MockDefaultGenerator generator = new MockDefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.opts(clientOptInput).generate();

        GeneratorUtils.writeGeneratedFiles(generator);

        Path expectedContent = Paths.get("src/test/resources/orderedTags/output");
        Assert.assertTrue("Generated code and expected one are not similar. Look : " + outputPath.toString(), DirectoryUtils.isEqual(expectedContent, outputPath, true));

    }
}
