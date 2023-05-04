package invalidPackageName;

import invalidPackageName.Barcodes;
import invalidPackageName.HttpLink;
import invalidPackageName.LaboratoryLink;
import invalidPackageName.ProductDispensationPlace;
import invalidPackageName.ProductMarketStatus;
import invalidPackageName.ProductSecondaryType;
import invalidPackageName.ProductStatus;
import invalidPackageName.ProductType;
import invalidPackageName.Statistics;
import invalidPackageName.Vat;
import invalidPackageName.VidalPackageLink;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import com.fasterxml.jackson.annotation.*;
import java.util.Set;
import javax.validation.*;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.Objects;
/**
 * Product
 */

@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class Product  {
  @JsonProperty("anyType")
  private Object anyType = null;

  @JsonProperty("id")
  private Long id;

  @JsonProperty("vidalPackage")
  private JsonNullable<VidalPackageLink> vidalPackage = JsonNullable.undefined();

  @JsonProperty("isAutomaticVidalSyncEnabled")
  private Boolean isAutomaticVidalSyncEnabled;

  @JsonProperty("barcodes")
  private Barcodes barcodes;

  @JsonProperty("name")
  private String name;

  @JsonProperty("shortName")
  private JsonNullable<String> shortName = JsonNullable.undefined();

  @JsonProperty("dci")
  private JsonNullable<String> dci = JsonNullable.undefined();

  @JsonProperty("unitWeight")
  private JsonNullable<BigDecimal> unitWeight = JsonNullable.undefined();

  @JsonProperty("unitPrice")
  private JsonNullable<BigDecimal> unitPrice = JsonNullable.undefined();

  @JsonProperty("manufacturerPrice")
  private JsonNullable<BigDecimal> manufacturerPrice = JsonNullable.undefined();

  @JsonProperty("type")
  private JsonNullable<ProductType> type = JsonNullable.undefined();

  @JsonProperty("secondaryType")
  private JsonNullable<ProductSecondaryType> secondaryType = JsonNullable.undefined();

  @JsonProperty("laboratory")
  private JsonNullable<LaboratoryLink> laboratory = JsonNullable.undefined();

  @JsonProperty("vat")
  private JsonNullable<Vat> vat = JsonNullable.undefined();

  @JsonProperty("narcoticPrescription")
  private JsonNullable<Boolean> narcoticPrescription = JsonNullable.undefined();

  @JsonProperty("storageType")
  private JsonNullable<String> storageType = JsonNullable.undefined();

  @JsonProperty("status")
  private JsonNullable<ProductStatus> status = JsonNullable.undefined();

  @JsonProperty("marketStatus")
  private JsonNullable<ProductMarketStatus> marketStatus = JsonNullable.undefined();

  @JsonProperty("dispensationPlace")
  private JsonNullable<ProductDispensationPlace> dispensationPlace = JsonNullable.undefined();

  @JsonProperty("isOtc")
  private Boolean isOtc;

  @JsonProperty("isDrugInSport")
  private JsonNullable<Boolean> isDrugInSport = JsonNullable.undefined();

  @JsonProperty("images")
  private HttpLink images;

  @JsonProperty("createdAt")
  private OffsetDateTime createdAt;

  @JsonProperty("statistics")
  private Statistics statistics;

  @JsonProperty("restricted")
  private Boolean restricted;

  @JsonProperty("proscriptions")
  private HttpLink proscriptions;

  public Product anyType(Object anyType) {
    this.anyType = anyType;
    return this;
  }

   /**
   * Get anyType
   * @return anyType
  **/
    public Object getAnyType() {
    return anyType;
  }

  public void setAnyType(Object anyType) {
    this.anyType = anyType;
  }

  public Product id(Long id) {
    this.id = id;
    return this;
  }

   /**
   * Get id
   * @return id
  **/
    public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Product vidalPackage(VidalPackageLink vidalPackage) {
    this.vidalPackage = JsonNullable.of(vidalPackage);
    return this;
  }

   /**
   * Get vidalPackage
   * @return vidalPackage
  **/
    public JsonNullable<VidalPackageLink> getVidalPackage() {
    return vidalPackage;
  }

  public void setVidalPackage(JsonNullable<VidalPackageLink> vidalPackage) {
    this.vidalPackage = vidalPackage;
  }

  public Product isAutomaticVidalSyncEnabled(Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
    return this;
  }

   /**
   * Indicates if automatic synchronization to vidal is enabled
   * @return isAutomaticVidalSyncEnabled
  **/
    public Boolean getIsAutomaticVidalSyncEnabled() {
    return isAutomaticVidalSyncEnabled;
  }

  public void setIsAutomaticVidalSyncEnabled(Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
  }

  public Product barcodes(Barcodes barcodes) {
    this.barcodes = barcodes;
    return this;
  }

   /**
   * Get barcodes
   * @return barcodes
  **/
    public Barcodes getBarcodes() {
    return barcodes;
  }

  public void setBarcodes(Barcodes barcodes) {
    this.barcodes = barcodes;
  }

  public Product name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Get name
   * @return name
  **/
    public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Product shortName(String shortName) {
    this.shortName = JsonNullable.of(shortName);
    return this;
  }

   /**
   * Get shortName
   * @return shortName
  **/
    public JsonNullable<String> getShortName() {
    return shortName;
  }

  public void setShortName(JsonNullable<String> shortName) {
    this.shortName = shortName;
  }

  public Product dci(String dci) {
    this.dci = JsonNullable.of(dci);
    return this;
  }

   /**
   * Get dci
   * @return dci
  **/
    public JsonNullable<String> getDci() {
    return dci;
  }

  public void setDci(JsonNullable<String> dci) {
    this.dci = dci;
  }

  public Product unitWeight(BigDecimal unitWeight) {
    this.unitWeight = JsonNullable.of(unitWeight);
    return this;
  }

   /**
   * Weight of a single unit in grams
   * minimum: 1
   * @return unitWeight
  **/
    public JsonNullable<BigDecimal> getUnitWeight() {
    return unitWeight;
  }

  public void setUnitWeight(JsonNullable<BigDecimal> unitWeight) {
    this.unitWeight = unitWeight;
  }

  public Product unitPrice(BigDecimal unitPrice) {
    this.unitPrice = JsonNullable.of(unitPrice);
    return this;
  }

   /**
   * Public price of the product
   * @return unitPrice
  **/
    public JsonNullable<BigDecimal> getUnitPrice() {
    return unitPrice;
  }

  public void setUnitPrice(JsonNullable<BigDecimal> unitPrice) {
    this.unitPrice = unitPrice;
  }

  public Product manufacturerPrice(BigDecimal manufacturerPrice) {
    this.manufacturerPrice = JsonNullable.of(manufacturerPrice);
    return this;
  }

   /**
   * Manufacturer price of the product
   * @return manufacturerPrice
  **/
    public JsonNullable<BigDecimal> getManufacturerPrice() {
    return manufacturerPrice;
  }

  public void setManufacturerPrice(JsonNullable<BigDecimal> manufacturerPrice) {
    this.manufacturerPrice = manufacturerPrice;
  }

  public Product type(ProductType type) {
    this.type = JsonNullable.of(type);
    return this;
  }

   /**
   * Get type
   * @return type
  **/
    public JsonNullable<ProductType> getType() {
    return type;
  }

  public void setType(JsonNullable<ProductType> type) {
    this.type = type;
  }

  public Product secondaryType(ProductSecondaryType secondaryType) {
    this.secondaryType = JsonNullable.of(secondaryType);
    return this;
  }

   /**
   * Get secondaryType
   * @return secondaryType
  **/
    public JsonNullable<ProductSecondaryType> getSecondaryType() {
    return secondaryType;
  }

  public void setSecondaryType(JsonNullable<ProductSecondaryType> secondaryType) {
    this.secondaryType = secondaryType;
  }

  public Product laboratory(LaboratoryLink laboratory) {
    this.laboratory = JsonNullable.of(laboratory);
    return this;
  }

   /**
   * Get laboratory
   * @return laboratory
  **/
    public JsonNullable<LaboratoryLink> getLaboratory() {
    return laboratory;
  }

  public void setLaboratory(JsonNullable<LaboratoryLink> laboratory) {
    this.laboratory = laboratory;
  }

  public Product vat(Vat vat) {
    this.vat = JsonNullable.of(vat);
    return this;
  }

   /**
   * Get vat
   * @return vat
  **/
    public JsonNullable<Vat> getVat() {
    return vat;
  }

  public void setVat(JsonNullable<Vat> vat) {
    this.vat = vat;
  }

  public Product narcoticPrescription(Boolean narcoticPrescription) {
    this.narcoticPrescription = JsonNullable.of(narcoticPrescription);
    return this;
  }

   /**
   * Get narcoticPrescription
   * @return narcoticPrescription
  **/
    public JsonNullable<Boolean> getNarcoticPrescription() {
    return narcoticPrescription;
  }

  public void setNarcoticPrescription(JsonNullable<Boolean> narcoticPrescription) {
    this.narcoticPrescription = narcoticPrescription;
  }

  public Product storageType(String storageType) {
    this.storageType = JsonNullable.of(storageType);
    return this;
  }

   /**
   * Get storageType
   * @return storageType
  **/
    public JsonNullable<String> getStorageType() {
    return storageType;
  }

  public void setStorageType(JsonNullable<String> storageType) {
    this.storageType = storageType;
  }

  public Product status(ProductStatus status) {
    this.status = JsonNullable.of(status);
    return this;
  }

   /**
   * Get status
   * @return status
  **/
    public JsonNullable<ProductStatus> getStatus() {
    return status;
  }

  public void setStatus(JsonNullable<ProductStatus> status) {
    this.status = status;
  }

  public Product marketStatus(ProductMarketStatus marketStatus) {
    this.marketStatus = JsonNullable.of(marketStatus);
    return this;
  }

   /**
   * Get marketStatus
   * @return marketStatus
  **/
    public JsonNullable<ProductMarketStatus> getMarketStatus() {
    return marketStatus;
  }

  public void setMarketStatus(JsonNullable<ProductMarketStatus> marketStatus) {
    this.marketStatus = marketStatus;
  }

  public Product dispensationPlace(ProductDispensationPlace dispensationPlace) {
    this.dispensationPlace = JsonNullable.of(dispensationPlace);
    return this;
  }

   /**
   * Get dispensationPlace
   * @return dispensationPlace
  **/
    public JsonNullable<ProductDispensationPlace> getDispensationPlace() {
    return dispensationPlace;
  }

  public void setDispensationPlace(JsonNullable<ProductDispensationPlace> dispensationPlace) {
    this.dispensationPlace = dispensationPlace;
  }

  public Product isOtc(Boolean isOtc) {
    this.isOtc = isOtc;
    return this;
  }

   /**
   * Get isOtc
   * @return isOtc
  **/
    public Boolean getIsOtc() {
    return isOtc;
  }

  public void setIsOtc(Boolean isOtc) {
    this.isOtc = isOtc;
  }

  public Product isDrugInSport(Boolean isDrugInSport) {
    this.isDrugInSport = JsonNullable.of(isDrugInSport);
    return this;
  }

   /**
   * Get isDrugInSport
   * @return isDrugInSport
  **/
    public JsonNullable<Boolean> getIsDrugInSport() {
    return isDrugInSport;
  }

  public void setIsDrugInSport(JsonNullable<Boolean> isDrugInSport) {
    this.isDrugInSport = isDrugInSport;
  }

  public Product images(HttpLink images) {
    this.images = images;
    return this;
  }

   /**
   * Get images
   * @return images
  **/
    public HttpLink getImages() {
    return images;
  }

  public void setImages(HttpLink images) {
    this.images = images;
  }

  public Product createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

   /**
   * Creation date of this product
   * @return createdAt
  **/
    public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public Product statistics(Statistics statistics) {
    this.statistics = statistics;
    return this;
  }

   /**
   * Get statistics
   * @return statistics
  **/
    public Statistics getStatistics() {
    return statistics;
  }

  public void setStatistics(Statistics statistics) {
    this.statistics = statistics;
  }

  public Product restricted(Boolean restricted) {
    this.restricted = restricted;
    return this;
  }

   /**
   * If True, can only be sold by LABORATORY. If False, it can be sold by anyone.
   * @return restricted
  **/
    public Boolean getRestricted() {
    return restricted;
  }

  public void setRestricted(Boolean restricted) {
    this.restricted = restricted;
  }

  public Product proscriptions(HttpLink proscriptions) {
    this.proscriptions = proscriptions;
    return this;
  }

   /**
   * Get proscriptions
   * @return proscriptions
  **/
    public HttpLink getProscriptions() {
    return proscriptions;
  }

  public void setProscriptions(HttpLink proscriptions) {
    this.proscriptions = proscriptions;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Product product = (Product) o;
    return Objects.equals(anyType, product.anyType) &&
        Objects.equals(id, product.id) &&
        Objects.equals(vidalPackage, product.vidalPackage) &&
        Objects.equals(isAutomaticVidalSyncEnabled, product.isAutomaticVidalSyncEnabled) &&
        Objects.equals(barcodes, product.barcodes) &&
        Objects.equals(name, product.name) &&
        Objects.equals(shortName, product.shortName) &&
        Objects.equals(dci, product.dci) &&
        Objects.equals(unitWeight, product.unitWeight) &&
        Objects.equals(unitPrice, product.unitPrice) &&
        Objects.equals(manufacturerPrice, product.manufacturerPrice) &&
        Objects.equals(type, product.type) &&
        Objects.equals(secondaryType, product.secondaryType) &&
        Objects.equals(laboratory, product.laboratory) &&
        Objects.equals(vat, product.vat) &&
        Objects.equals(narcoticPrescription, product.narcoticPrescription) &&
        Objects.equals(storageType, product.storageType) &&
        Objects.equals(status, product.status) &&
        Objects.equals(marketStatus, product.marketStatus) &&
        Objects.equals(dispensationPlace, product.dispensationPlace) &&
        Objects.equals(isOtc, product.isOtc) &&
        Objects.equals(isDrugInSport, product.isDrugInSport) &&
        Objects.equals(images, product.images) &&
        Objects.equals(createdAt, product.createdAt) &&
        Objects.equals(statistics, product.statistics) &&
        Objects.equals(restricted, product.restricted) &&
        Objects.equals(proscriptions, product.proscriptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anyType, id, vidalPackage, isAutomaticVidalSyncEnabled, barcodes, name, shortName, dci, unitWeight, unitPrice, manufacturerPrice, type, secondaryType, laboratory, vat, narcoticPrescription, storageType, status, marketStatus, dispensationPlace, isOtc, isDrugInSport, images, createdAt, statistics, restricted, proscriptions);
  }

  @SuppressWarnings("StringBufferReplaceableByString")
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Product {\n");
    
    sb.append("    anyType: ").append(toIndentedString(anyType)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    vidalPackage: ").append(toIndentedString(vidalPackage)).append("\n");
    sb.append("    isAutomaticVidalSyncEnabled: ").append(toIndentedString(isAutomaticVidalSyncEnabled)).append("\n");
    sb.append("    barcodes: ").append(toIndentedString(barcodes)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    shortName: ").append(toIndentedString(shortName)).append("\n");
    sb.append("    dci: ").append(toIndentedString(dci)).append("\n");
    sb.append("    unitWeight: ").append(toIndentedString(unitWeight)).append("\n");
    sb.append("    unitPrice: ").append(toIndentedString(unitPrice)).append("\n");
    sb.append("    manufacturerPrice: ").append(toIndentedString(manufacturerPrice)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    secondaryType: ").append(toIndentedString(secondaryType)).append("\n");
    sb.append("    laboratory: ").append(toIndentedString(laboratory)).append("\n");
    sb.append("    vat: ").append(toIndentedString(vat)).append("\n");
    sb.append("    narcoticPrescription: ").append(toIndentedString(narcoticPrescription)).append("\n");
    sb.append("    storageType: ").append(toIndentedString(storageType)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    marketStatus: ").append(toIndentedString(marketStatus)).append("\n");
    sb.append("    dispensationPlace: ").append(toIndentedString(dispensationPlace)).append("\n");
    sb.append("    isOtc: ").append(toIndentedString(isOtc)).append("\n");
    sb.append("    isDrugInSport: ").append(toIndentedString(isDrugInSport)).append("\n");
    sb.append("    images: ").append(toIndentedString(images)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    statistics: ").append(toIndentedString(statistics)).append("\n");
    sb.append("    restricted: ").append(toIndentedString(restricted)).append("\n");
    sb.append("    proscriptions: ").append(toIndentedString(proscriptions)).append("\n");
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

