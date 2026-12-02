import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
import org.openapitools.codegen.config.CodegenConfigurator;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SpringCloudFeignClientCodegenTest {

    public static Stream<Pair<String, String>> data() {
        return Stream.of(
                Pair.of("test/resources/petStore", "petstore"),
                Pair.of("test/resources/codeWithInheritance", "openapi"),
                Pair.of("test/resources/enumPathParam", "openapi"),
                Pair.of("test/resources/simpleCode", "openapi"),
                Pair.of("test/resources/apiKey", "openapi"),
                Pair.of("test/resources/arrayOfReferencedEnum", "openapi"),
                Pair.of("test/resources/multipleOneOfWithDiscriminator", "openapi"),
                Pair.of("test/resources/nullableRef", "openapi"),
                Pair.of("test/resources/oneOfWithDiscriminator", "openapi"),
                Pair.of("test/resources/oneOfDiscriminatorRef", "openapi"),
                Pair.of("test/resources/orderedTags", "openapi"),
                Pair.of("test/resources/xRestrict", "openapi"),
                Pair.of("test/resources/productApi", "product"),
                Pair.of("test/resources/multiContentType", "openapi")
        );
    }

    @ParameterizedTest
    @MethodSource("data")
    public void generateCodegen(Pair<String, String> pair) throws IOException {
        File tempDirectory = Files.createTempDirectory("test").toFile();
        Path outputPath = Files.createDirectory(tempDirectory.toPath().resolve("myModule"));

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
                    .resolve("src/" + pair.getLeft());
        }

        Map<String, Object> properties = new HashMap<>();
        properties.put("hideGenerationTimestamp", true);
        properties.put("splitOperationsByContentType", true);
        final CodegenConfigurator configurator = new CodegenConfigurator()
                .setGeneratorName("spring-cloud-feign-client")
                .setAdditionalProperties(properties)
                .setInputSpec(inputPath + "/" + pair.getLeft() + "/" + pair.getRight() + ".yaml")
                .setOutputDir(outputPath.toString().replace("\\", "/"));

        DefaultGenerator generator = new DefaultGenerator();
        final ClientOptInput clientOptInput = configurator.toClientOptInput();
        generator.setGenerateMetadata(false); // Avoid generating metadata as they are platform line ending dependent
        generator.opts(clientOptInput).generate();

        Path expectedContent = Paths.get("src/" + pair.getLeft());
        assertTrue(DirectoryUtils.isEqual(expectedContent, outputPath, true), "Generated code and expected one are not similar. Look : " + outputPath + " and " + expectedContent);
    }
}
