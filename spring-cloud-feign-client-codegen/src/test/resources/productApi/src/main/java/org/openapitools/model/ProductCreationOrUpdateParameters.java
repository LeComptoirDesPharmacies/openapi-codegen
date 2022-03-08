package org.openapitools.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import org.openapitools.model.Barcodes;
import org.openapitools.model.ProductDispensationPlace;
import org.openapitools.model.ProductMarketStatus;
import org.openapitools.model.ProductStatus;
import org.openapitools.jackson.nullable.JsonNullable;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * ProductCreationOrUpdateParameters
 */

public class ProductCreationOrUpdateParameters {
  @JsonProperty("vidalPackageId")
  private JsonNullable<Long> vidalPackageId = JsonNullable.undefined();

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

  @JsonProperty("typeId")
  private JsonNullable<String> typeId = JsonNullable.undefined();

  @JsonProperty("secondaryTypeId")
  private JsonNullable<String> secondaryTypeId = JsonNullable.undefined();

  @JsonProperty("refundRate")
  private JsonNullable<String> refundRate = JsonNullable.undefined();

  @JsonProperty("laboratoryId")
  private JsonNullable<Long> laboratoryId = JsonNullable.undefined();

  @JsonProperty("vatId")
  private JsonNullable<String> vatId = JsonNullable.undefined();

  @JsonProperty("narcoticPrescription")
  private JsonNullable<Boolean> narcoticPrescription = JsonNullable.undefined();

  @JsonProperty("storageType")
  private JsonNullable<String> storageType = JsonNullable.undefined();

  @JsonProperty("marketStatus")
  private JsonNullable<ProductMarketStatus> marketStatus = JsonNullable.undefined();

  @JsonProperty("status")
  private ProductStatus status;

  @JsonProperty("dispensationPlace")
  private JsonNullable<ProductDispensationPlace> dispensationPlace = JsonNullable.undefined();

  @JsonProperty("isOtc")
  private Boolean isOtc;

  @JsonProperty("isDrugInSport")
  private JsonNullable<Boolean> isDrugInSport = JsonNullable.undefined();

  public ProductCreationOrUpdateParameters vidalPackageId(Long vidalPackageId) {
    this.vidalPackageId = JsonNullable.of(vidalPackageId);
    return this;
  }

  /**
   * Set vidal package id of product. If vidalPackageId is set:   - Product will be created/synchronized from vidal data.   - More fields can be added to override data (after sync) If vidalPackageId is not set:   - Given product is created/updated without vidal sync Restrictions :   - You should be from role 'ADMINISTRATOR' to update it. 
   * @return vidalPackageId
  */
  @ApiModelProperty(value = "Set vidal package id of product. If vidalPackageId is set:   - Product will be created/synchronized from vidal data.   - More fields can be added to override data (after sync) If vidalPackageId is not set:   - Given product is created/updated without vidal sync Restrictions :   - You should be from role 'ADMINISTRATOR' to update it. ")


  public JsonNullable<Long> getVidalPackageId() {
    return vidalPackageId;
  }

  public void setVidalPackageId(JsonNullable<Long> vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
  }

  public ProductCreationOrUpdateParameters isAutomaticVidalSyncEnabled(Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
    return this;
  }

  /**
   * Set automatic synchronization to vidal enabled or not. Automatic does not mean periodic here. It means sync can be done without it's clearly asked (Ex: When product is selected in the front end, or when product details export is requested). Triggers (single) synchronization to vidal if set to true. Restrictions :   - You should be from role 'ADMINISTRATOR' to change its value. Otherwise,     you can just set it from true to true to trigger a (single) vidal synchronization. 
   * @return isAutomaticVidalSyncEnabled
  */
  @ApiModelProperty(value = "Set automatic synchronization to vidal enabled or not. Automatic does not mean periodic here. It means sync can be done without it's clearly asked (Ex: When product is selected in the front end, or when product details export is requested). Triggers (single) synchronization to vidal if set to true. Restrictions :   - You should be from role 'ADMINISTRATOR' to change its value. Otherwise,     you can just set it from true to true to trigger a (single) vidal synchronization. ")


  public Boolean getIsAutomaticVidalSyncEnabled() {
    return isAutomaticVidalSyncEnabled;
  }

  public void setIsAutomaticVidalSyncEnabled(Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
  }

  public ProductCreationOrUpdateParameters barcodes(Barcodes barcodes) {
    this.barcodes = barcodes;
    return this;
  }

  /**
   * Get barcodes
   * @return barcodes
  */
  @ApiModelProperty(value = "")

  @Valid

  public Barcodes getBarcodes() {
    return barcodes;
  }

  public void setBarcodes(Barcodes barcodes) {
    this.barcodes = barcodes;
  }

  public ProductCreationOrUpdateParameters name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
  */
  @ApiModelProperty(value = "")


  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public ProductCreationOrUpdateParameters shortName(String shortName) {
    this.shortName = JsonNullable.of(shortName);
    return this;
  }

  /**
   * Get shortName
   * @return shortName
  */
  @ApiModelProperty(value = "")


  public JsonNullable<String> getShortName() {
    return shortName;
  }

  public void setShortName(JsonNullable<String> shortName) {
    this.shortName = shortName;
  }

  public ProductCreationOrUpdateParameters dci(String dci) {
    this.dci = JsonNullable.of(dci);
    return this;
  }

  /**
   * Get dci
   * @return dci
  */
  @ApiModelProperty(value = "")


  public JsonNullable<String> getDci() {
    return dci;
  }

  public void setDci(JsonNullable<String> dci) {
    this.dci = dci;
  }

  public ProductCreationOrUpdateParameters unitWeight(BigDecimal unitWeight) {
    this.unitWeight = JsonNullable.of(unitWeight);
    return this;
  }

  /**
   * Weight of a single unit in grams
   * minimum: 1
   * @return unitWeight
  */
  @ApiModelProperty(value = "Weight of a single unit in grams")

  @Valid
@DecimalMin("1")
  public JsonNullable<BigDecimal> getUnitWeight() {
    return unitWeight;
  }

  public void setUnitWeight(JsonNullable<BigDecimal> unitWeight) {
    this.unitWeight = unitWeight;
  }

  public ProductCreationOrUpdateParameters unitPrice(BigDecimal unitPrice) {
    this.unitPrice = JsonNullable.of(unitPrice);
    return this;
  }

  /**
   * Public price of the product
   * @return unitPrice
  */
  @ApiModelProperty(value = "Public price of the product")

  @Valid

  public JsonNullable<BigDecimal> getUnitPrice() {
    return unitPrice;
  }

  public void setUnitPrice(JsonNullable<BigDecimal> unitPrice) {
    this.unitPrice = unitPrice;
  }

  public ProductCreationOrUpdateParameters manufacturerPrice(BigDecimal manufacturerPrice) {
    this.manufacturerPrice = JsonNullable.of(manufacturerPrice);
    return this;
  }

  /**
   * Manufacturer price of the product
   * @return manufacturerPrice
  */
  @ApiModelProperty(value = "Manufacturer price of the product")

  @Valid

  public JsonNullable<BigDecimal> getManufacturerPrice() {
    return manufacturerPrice;
  }

  public void setManufacturerPrice(JsonNullable<BigDecimal> manufacturerPrice) {
    this.manufacturerPrice = manufacturerPrice;
  }

  public ProductCreationOrUpdateParameters typeId(String typeId) {
    this.typeId = JsonNullable.of(typeId);
    return this;
  }

  /**
   * Product Type Identifier
   * @return typeId
  */
  @ApiModelProperty(value = "Product Type Identifier")


  public JsonNullable<String> getTypeId() {
    return typeId;
  }

  public void setTypeId(JsonNullable<String> typeId) {
    this.typeId = typeId;
  }

  public ProductCreationOrUpdateParameters secondaryTypeId(String secondaryTypeId) {
    this.secondaryTypeId = JsonNullable.of(secondaryTypeId);
    return this;
  }

  /**
   * Product Secondary Type Identifier
   * @return secondaryTypeId
  */
  @ApiModelProperty(value = "Product Secondary Type Identifier")


  public JsonNullable<String> getSecondaryTypeId() {
    return secondaryTypeId;
  }

  public void setSecondaryTypeId(JsonNullable<String> secondaryTypeId) {
    this.secondaryTypeId = secondaryTypeId;
  }

  public ProductCreationOrUpdateParameters refundRate(String refundRate) {
    this.refundRate = JsonNullable.of(refundRate);
    return this;
  }

  /**
   * Get refundRate
   * @return refundRate
  */
  @ApiModelProperty(value = "")


  public JsonNullable<String> getRefundRate() {
    return refundRate;
  }

  public void setRefundRate(JsonNullable<String> refundRate) {
    this.refundRate = refundRate;
  }

  public ProductCreationOrUpdateParameters laboratoryId(Long laboratoryId) {
    this.laboratoryId = JsonNullable.of(laboratoryId);
    return this;
  }

  /**
   * Laboratory ID
   * @return laboratoryId
  */
  @ApiModelProperty(value = "Laboratory ID")


  public JsonNullable<Long> getLaboratoryId() {
    return laboratoryId;
  }

  public void setLaboratoryId(JsonNullable<Long> laboratoryId) {
    this.laboratoryId = laboratoryId;
  }

  public ProductCreationOrUpdateParameters vatId(String vatId) {
    this.vatId = JsonNullable.of(vatId);
    return this;
  }

  /**
   * VAT identifier
   * @return vatId
  */
  @ApiModelProperty(value = "VAT identifier")


  public JsonNullable<String> getVatId() {
    return vatId;
  }

  public void setVatId(JsonNullable<String> vatId) {
    this.vatId = vatId;
  }

  public ProductCreationOrUpdateParameters narcoticPrescription(Boolean narcoticPrescription) {
    this.narcoticPrescription = JsonNullable.of(narcoticPrescription);
    return this;
  }

  /**
   * Get narcoticPrescription
   * @return narcoticPrescription
  */
  @ApiModelProperty(value = "")


  public JsonNullable<Boolean> getNarcoticPrescription() {
    return narcoticPrescription;
  }

  public void setNarcoticPrescription(JsonNullable<Boolean> narcoticPrescription) {
    this.narcoticPrescription = narcoticPrescription;
  }

  public ProductCreationOrUpdateParameters storageType(String storageType) {
    this.storageType = JsonNullable.of(storageType);
    return this;
  }

  /**
   * Get storageType
   * @return storageType
  */
  @ApiModelProperty(value = "")


  public JsonNullable<String> getStorageType() {
    return storageType;
  }

  public void setStorageType(JsonNullable<String> storageType) {
    this.storageType = storageType;
  }

  public ProductCreationOrUpdateParameters marketStatus(ProductMarketStatus marketStatus) {
    this.marketStatus = JsonNullable.of(marketStatus);
    return this;
  }

  /**
   * Get marketStatus
   * @return marketStatus
  */
  @ApiModelProperty(value = "")

  @Valid

  public JsonNullable<ProductMarketStatus> getMarketStatus() {
    return marketStatus;
  }

  public void setMarketStatus(JsonNullable<ProductMarketStatus> marketStatus) {
    this.marketStatus = marketStatus;
  }

  public ProductCreationOrUpdateParameters status(ProductStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
  */
  @ApiModelProperty(value = "")

  @Valid

  public ProductStatus getStatus() {
    return status;
  }

  public void setStatus(ProductStatus status) {
    this.status = status;
  }

  public ProductCreationOrUpdateParameters dispensationPlace(ProductDispensationPlace dispensationPlace) {
    this.dispensationPlace = JsonNullable.of(dispensationPlace);
    return this;
  }

  /**
   * Get dispensationPlace
   * @return dispensationPlace
  */
  @ApiModelProperty(value = "")

  @Valid

  public JsonNullable<ProductDispensationPlace> getDispensationPlace() {
    return dispensationPlace;
  }

  public void setDispensationPlace(JsonNullable<ProductDispensationPlace> dispensationPlace) {
    this.dispensationPlace = dispensationPlace;
  }

  public ProductCreationOrUpdateParameters isOtc(Boolean isOtc) {
    this.isOtc = isOtc;
    return this;
  }

  /**
   * Get isOtc
   * @return isOtc
  */
  @ApiModelProperty(value = "")


  public Boolean getIsOtc() {
    return isOtc;
  }

  public void setIsOtc(Boolean isOtc) {
    this.isOtc = isOtc;
  }

  public ProductCreationOrUpdateParameters isDrugInSport(Boolean isDrugInSport) {
    this.isDrugInSport = JsonNullable.of(isDrugInSport);
    return this;
  }

  /**
   * Get isDrugInSport
   * @return isDrugInSport
  */
  @ApiModelProperty(value = "")


  public JsonNullable<Boolean> getIsDrugInSport() {
    return isDrugInSport;
  }

  public void setIsDrugInSport(JsonNullable<Boolean> isDrugInSport) {
    this.isDrugInSport = isDrugInSport;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductCreationOrUpdateParameters productCreationOrUpdateParameters = (ProductCreationOrUpdateParameters) o;
    return Objects.equals(this.vidalPackageId, productCreationOrUpdateParameters.vidalPackageId) &&
        Objects.equals(this.isAutomaticVidalSyncEnabled, productCreationOrUpdateParameters.isAutomaticVidalSyncEnabled) &&
        Objects.equals(this.barcodes, productCreationOrUpdateParameters.barcodes) &&
        Objects.equals(this.name, productCreationOrUpdateParameters.name) &&
        Objects.equals(this.shortName, productCreationOrUpdateParameters.shortName) &&
        Objects.equals(this.dci, productCreationOrUpdateParameters.dci) &&
        Objects.equals(this.unitWeight, productCreationOrUpdateParameters.unitWeight) &&
        Objects.equals(this.unitPrice, productCreationOrUpdateParameters.unitPrice) &&
        Objects.equals(this.manufacturerPrice, productCreationOrUpdateParameters.manufacturerPrice) &&
        Objects.equals(this.typeId, productCreationOrUpdateParameters.typeId) &&
        Objects.equals(this.secondaryTypeId, productCreationOrUpdateParameters.secondaryTypeId) &&
        Objects.equals(this.refundRate, productCreationOrUpdateParameters.refundRate) &&
        Objects.equals(this.laboratoryId, productCreationOrUpdateParameters.laboratoryId) &&
        Objects.equals(this.vatId, productCreationOrUpdateParameters.vatId) &&
        Objects.equals(this.narcoticPrescription, productCreationOrUpdateParameters.narcoticPrescription) &&
        Objects.equals(this.storageType, productCreationOrUpdateParameters.storageType) &&
        Objects.equals(this.marketStatus, productCreationOrUpdateParameters.marketStatus) &&
        Objects.equals(this.status, productCreationOrUpdateParameters.status) &&
        Objects.equals(this.dispensationPlace, productCreationOrUpdateParameters.dispensationPlace) &&
        Objects.equals(this.isOtc, productCreationOrUpdateParameters.isOtc) &&
        Objects.equals(this.isDrugInSport, productCreationOrUpdateParameters.isDrugInSport);
  }

  @Override
  public int hashCode() {
    return Objects.hash(vidalPackageId, isAutomaticVidalSyncEnabled, barcodes, name, shortName, dci, unitWeight, unitPrice, manufacturerPrice, typeId, secondaryTypeId, refundRate, laboratoryId, vatId, narcoticPrescription, storageType, marketStatus, status, dispensationPlace, isOtc, isDrugInSport);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductCreationOrUpdateParameters {\n");
    
    sb.append("    vidalPackageId: ").append(toIndentedString(vidalPackageId)).append("\n");
    sb.append("    isAutomaticVidalSyncEnabled: ").append(toIndentedString(isAutomaticVidalSyncEnabled)).append("\n");
    sb.append("    barcodes: ").append(toIndentedString(barcodes)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    shortName: ").append(toIndentedString(shortName)).append("\n");
    sb.append("    dci: ").append(toIndentedString(dci)).append("\n");
    sb.append("    unitWeight: ").append(toIndentedString(unitWeight)).append("\n");
    sb.append("    unitPrice: ").append(toIndentedString(unitPrice)).append("\n");
    sb.append("    manufacturerPrice: ").append(toIndentedString(manufacturerPrice)).append("\n");
    sb.append("    typeId: ").append(toIndentedString(typeId)).append("\n");
    sb.append("    secondaryTypeId: ").append(toIndentedString(secondaryTypeId)).append("\n");
    sb.append("    refundRate: ").append(toIndentedString(refundRate)).append("\n");
    sb.append("    laboratoryId: ").append(toIndentedString(laboratoryId)).append("\n");
    sb.append("    vatId: ").append(toIndentedString(vatId)).append("\n");
    sb.append("    narcoticPrescription: ").append(toIndentedString(narcoticPrescription)).append("\n");
    sb.append("    storageType: ").append(toIndentedString(storageType)).append("\n");
    sb.append("    marketStatus: ").append(toIndentedString(marketStatus)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    dispensationPlace: ").append(toIndentedString(dispensationPlace)).append("\n");
    sb.append("    isOtc: ").append(toIndentedString(isOtc)).append("\n");
    sb.append("    isDrugInSport: ").append(toIndentedString(isDrugInSport)).append("\n");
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
