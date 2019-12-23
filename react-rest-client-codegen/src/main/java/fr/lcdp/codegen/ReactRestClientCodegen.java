package fr.lcdp.codegen;

import org.openapitools.codegen.*;
import org.openapitools.codegen.languages.SpringCodegen;
import org.openapitools.codegen.languages.TypeScriptFetchClientCodegen;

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
}