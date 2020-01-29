package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.parameters.RequestBody;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.SpringCodegen;
import org.openapitools.codegen.languages.TypeScriptFetchClientCodegen;
import org.openapitools.codegen.utils.ModelUtils;

import java.io.File;
import java.util.*;

import static org.apache.commons.lang3.StringUtils.capitalize;

public class ReactRestClientCodegen extends TypeScriptFetchClientCodegen {

  /**
   * Configures the type of generator.
   *
   * @return  the CodegenType for this generator
   * @see     org.openapitools.codegen.CodegenType
   */
  public CodegenType getTag() {
    return CodegenType.OTHER;
  }

  /**
   * Configures a friendly name for the generator.  This will be used by the generator
   * to select the library with the -g flag.
   *
   * @return the friendly name for the generator
   */
  public String getName() {
    return "react-rest-client";
  }

  /**
   * Returns human-friendly help for the generator.  Provide the consumer with help
   * tips, parameters here
   *
   * @return A string value for the help message
   */
  public String getHelp() {
    return "Generates a react reset client library.";
  }

  public ReactRestClientCodegen() {
    super();

  }

  @Override
  public void processOpts() {
    super.processOpts();

    this.modelTemplateFiles.remove("models.mustache");
    this.modelTemplateFiles.put("custom-rrcc/models.mustache", ".ts");

    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("runtime.mustache");
    });
    this.supportingFiles.add(new SupportingFile("custom-rrcc/runtime.mustache", "src", "runtime.ts"));

    // Fix : gitignore will contain "INPUT STREAM CONTENT: from template 'typescript-fetch\gitignore'" without this fix
    supportingFiles.removeIf(supportingFile -> {
      return supportingFile.templateFile.equals("gitignore");
    });
    this.supportingFiles.add(new SupportingFile("custom-rrcc/gitignore.mustache", "", ".gitignore"));
  }

  @Override
  public List<CodegenParameter> fromRequestBodyToFormParameters(RequestBody body, Set<String> imports) {
    System.out.println("---------");

        Schema schema = ModelUtils.getSchemaFromRequestBody(body);
        schema = ModelUtils.getReferencedSchema(this.openAPI, schema);
        if (schema.getProperties() != null && !schema.getProperties().isEmpty()) {
          Map<String, Schema> properties = schema.getProperties();
          for (Map.Entry<String, Schema> entry : properties.entrySet()) {
            CodegenParameter codegenParameter = CodegenModelFactory.newInstance(CodegenModelType.PARAMETER);

            // key => property name
                // value => property schema
                String collectionFormat = null;
                Schema s = entry.getValue();
                // array of schema
                if (ModelUtils.isArraySchema(s)) {
                  System.out.println(entry);
                  s.getType()
                }
          }
        }
        List<CodegenParameter> parameters = super.fromRequestBodyToFormParameters(body, imports);

        if (body != null) {
            String contentType = this.getContentType(body);
            Boolean isMultipart = contentType.toLowerCase(Locale.ROOT).startsWith("multipart");

            if (isMultipart)
            {
                for (CodegenParameter parameter : parameters) {
                    if (parameter.isListContainer && Objects.equals(parameter.baseType, "Blob") {
                        parameter.isCollectionFormatMulti = true;
                    }
                }
            }
        }


        return parameters;
  }

  @Override
  public CodegenParameter fromParameter(Parameter parameter, Set<String> imports) {
    System.out.println("############");
    System.out.println(parameter.getExplode());
    System.out.println(parameter.getName());

    return super.fromParameter(parameter, imports);
  }
}