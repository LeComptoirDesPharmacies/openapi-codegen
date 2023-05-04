package invalidPackageName;

import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * Barcodes
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Barcodes  {
  @JsonProperty("cip")
  private JsonNullable<String> cip = JsonNullable.undefined();

  @JsonProperty("cip13")
  private JsonNullable<String> cip13 = JsonNullable.undefined();

  @JsonProperty("ean")
  private JsonNullable<String> ean = JsonNullable.undefined();

  public Barcodes cip(String cip) {
    this.cip = JsonNullable.of(cip);
    return this;
  }

   /**
   * Get cip
   * @return cip
  **/
    public JsonNullable<String> getCip() {
    return cip;
  }

  public void setCip(JsonNullable<String> cip) {
    this.cip = cip;
  }

  public Barcodes cip13(String cip13) {
    this.cip13 = JsonNullable.of(cip13);
    return this;
  }

   /**
   * Get cip13
   * @return cip13
  **/
    public JsonNullable<String> getCip13() {
    return cip13;
  }

  public void setCip13(JsonNullable<String> cip13) {
    this.cip13 = cip13;
  }

  public Barcodes ean(String ean) {
    this.ean = JsonNullable.of(ean);
    return this;
  }

   /**
   * Get ean
   * @return ean
  **/
    public JsonNullable<String> getEan() {
    return ean;
  }

  public void setEan(JsonNullable<String> ean) {
    this.ean = ean;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Barcodes barcodes = (Barcodes) o;
    return Objects.equals(cip, barcodes.cip) &&
        Objects.equals(cip13, barcodes.cip13) &&
        Objects.equals(ean, barcodes.ean);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cip, cip13, ean);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Barcodes {\n");
    
    sb.append("    cip: ").append(toIndentedString(cip)).append("\n");
    sb.append("    cip13: ").append(toIndentedString(cip13)).append("\n");
    sb.append("    ean: ").append(toIndentedString(ean)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

