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

    this.enumPropertyNaming = CodegenConstants.ENUM_PROPERTY_NAMING_TYPE.UPPERCASE;


    this.apiTemplateFiles.remove("apis.mustache");
    this.apiTemplateFiles.put("custom-rrcc/apis.mustache", ".ts");
  }

  @Override
  public String getTypeDeclaration(Schema p) {
    /**
     * A file is a DOM File rather than a bare Blob: File extends Blob and carries its name,
     * so FormData sends the right filename on upload and a download can be handed back named.
     */
    String typeDeclaration = super.getTypeDeclaration(p);
    if ("Blob".equals(typeDeclaration)) {
      return "File";
    }
    return typeDeclaration;
  }

  @Override
  public String sanitizeName(String name) {
    name = name.replaceAll(":", "_");
    return super.sanitizeName(name);
  }
}