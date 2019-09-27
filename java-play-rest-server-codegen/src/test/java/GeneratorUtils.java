import org.openapitools.codegen.MockDefaultGenerator;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class GeneratorUtils {
    public static void writeGeneratedFiles(MockDefaultGenerator generator) throws IOException {
        for (Map.Entry<String, String> entry: generator.getFiles().entrySet())
        {
            File newFile = new File(entry.getKey());
            newFile.getParentFile().mkdirs();

            try (OutputStreamWriter writer =
                         new OutputStreamWriter(new FileOutputStream(newFile), StandardCharsets.UTF_8))
            {
                writer.write(entry.getValue());
            }
        }
    }
}
