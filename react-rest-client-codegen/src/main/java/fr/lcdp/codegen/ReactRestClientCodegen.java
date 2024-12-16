package fr.lcdp.codegen;

import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.RequestBody;
import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.TypeScriptFetchClientCodegen;
import org.openapitools.codegen.utils.ModelUtils;

import java.util.*;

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

//    this.modelTemplateFiles.remove("models.mustache");
//    this.modelTemplateFiles.put("custom-rrcc/models.mustache", ".ts");

    this.modelTemplateFiles.remove("modelOneOf.mustache");
    this.modelTemplateFiles.put("custom-rrcc/modelOneOf.mustache", ".ts");
    this.modelTemplateFiles.remove("modelOneOfInterfaces.mustache");
    this.modelTemplateFiles.put("custom-rrcc/modelOneOfInterfaces.mustache", ".ts");

    this.apiTemplateFiles.remove("apis.mustache");
    this.apiTemplateFiles.put("custom-rrcc/apis.mustache", ".ts");

//    supportingFiles.removeIf(supportingFile -> {
//      return supportingFile.getTemplateFile().equals("runtime.mustache");
//    });
    this.supportingFiles.add(new SupportingFile("custom-rrcc/runtime.mustache", "src", "runtime.ts"));
//    this.supportingFiles.add(new SupportingFile("custom-rrcc/apis.mustache", "src", "apis.ts"));
    //this.supportingFiles.add(new SupportingFile("custom-rrcc/modelGeneric.mustache", "src", "modelGeneric.ts"));
//     this.supportingFiles.add(new SupportingFile("custom-rrcc/models.mustache", "src", "models.ts"));
    //this.supportingFiles.add(new SupportingFile("custom-rrcc/modelOneOf.mustache", "src", "modelOneOf.ts"));

    // Fix : gitignore will contain "INPUT STREAM CONTENT: from template 'typescript-fetch\gitignore'" without this fix
//    supportingFiles.removeIf(supportingFile -> {
//      return supportingFile.getTemplateFile().equals("gitignore");
//    });
    this.supportingFiles.add(new SupportingFile("custom-rrcc/gitignore.mustache", "", ".gitignore"));
  }

//  @Override
//  public List<CodegenParameter> fromRequestBodyToFormParameters(RequestBody body, Set<String> imports) {
//    List<CodegenParameter> parameters = super.fromRequestBodyToFormParameters(body, imports);
//    //Voir : https://github.com/OpenAPITools/openapi-generator/blob/master/modules/openapi-generator/src/main/resources/typescript-fetch/apis.mustache#L180
//    if (body != null) {
//      String contentType = this.getContentType(body);
//      boolean isMultipart = contentType.toLowerCase(Locale.ROOT).startsWith("multipart");
//      if (isMultipart) {
//        for (CodegenParameter parameter : parameters) {
//          if (parameter.getIsArray() && parameter.baseType.equals("Blob")) {
//            parameter.isCollectionFormatMulti = true;
//          }
//        }
//      }
//    }
//    return parameters;
//  }


}