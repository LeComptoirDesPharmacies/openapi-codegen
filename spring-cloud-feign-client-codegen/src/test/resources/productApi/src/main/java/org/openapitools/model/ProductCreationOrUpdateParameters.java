package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.math.BigDecimal;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.Barcodes;
import org.openapitools.model.ProductDispensationPlace;
import org.openapitools.model.ProductMarketStatus;
import org.openapitools.model.ProductStatus;
import org.springframework.lang.Nullable;
import java.util.NoSuchElementException;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ProductCreationOrUpdateParameters
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.25.0")
public class ProductCreationOrUpdateParameters {

  private JsonNullable<Long> vidalPackageId = JsonNullable.<Long>undefined();

  private @Nullable Boolean isAutomaticVidalSyncEnabled;

  private @Nullable Barcodes barcodes;

  private @Nullable String name;

  private JsonNullable<String> shortName = JsonNullable.<String>undefined();

  private JsonNullable<String> dci = JsonNullable.<String>undefined();

  private JsonNullable<@DecimalMin(value = "1") BigDecimal> unitWeight = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> unitPrice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> manufacturerPrice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<String> typeId = JsonNullable.<String>undefined();

  private JsonNullable<String> secondaryTypeId = JsonNullable.<String>undefined();

  private JsonNullable<String> refundRate = JsonNullable.<String>undefined();

  private JsonNullable<Long> laboratoryId = JsonNullable.<Long>undefined();

  private JsonNullable<String> vatId = JsonNullable.<String>undefined();

  private JsonNullable<Boolean> narcoticPrescription = JsonNullable.<Boolean>undefined();

  private JsonNullable<String> storageType = JsonNullable.<String>undefined();

  private JsonNullable<ProductMarketStatus> marketStatus = JsonNullable.<ProductMarketStatus>undefined();

  private @Nullable ProductStatus status;

  private JsonNullable<ProductDispensationPlace> dispensationPlace = JsonNullable.<ProductDispensationPlace>undefined();

  private @Nullable Boolean isOtc;

  private JsonNullable<Boolean> isDrugInSport = JsonNullable.<Boolean>undefined();

  public ProductCreationOrUpdateParameters vidalPackageId(Long vidalPackageId) {
    this.vidalPackageId = JsonNullable.of(vidalPackageId);
    return this;
  }

  /**
   * Set vidal package id of product. If vidalPackageId is set:   - Product will be created/synchronized from vidal data.   - More fields can be added to override data (after sync) If vidalPackageId is not set:   - Given product is created/updated without vidal sync Restrictions :   - You should be from role 'ADMINISTRATOR' to update it. 
   * @return vidalPackageId
   */
  
  @Schema(name = "vidalPackageId", description = "Set vidal package id of product. If vidalPackageId is set:   - Product will be created/synchronized from vidal data.   - More fields can be added to override data (after sync) If vidalPackageId is not set:   - Given product is created/updated without vidal sync Restrictions :   - You should be from role 'ADMINISTRATOR' to update it. ", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("vidalPackageId")
  public JsonNullable<Long> getVidalPackageId() {
    return vidalPackageId;
  }

  public void setVidalPackageId(JsonNullable<Long> vidalPackageId) {
    this.vidalPackageId = vidalPackageId;
  }

  public ProductCreationOrUpdateParameters isAutomaticVidalSyncEnabled(@Nullable Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
    return this;
  }

  /**
   * Set automatic synchronization to vidal enabled or not. Automatic does not mean periodic here. It means sync can be done without it's clearly asked (Ex: When product is selected in the front end, or when product details export is requested). Triggers (single) synchronization to vidal if set to true. Restrictions :   - You should be from role 'ADMINISTRATOR' to change its value. Otherwise,     you can just set it from true to true to trigger a (single) vidal synchronization. 
   * @return isAutomaticVidalSyncEnabled
   */
  
  @Schema(name = "isAutomaticVidalSyncEnabled", description = "Set automatic synchronization to vidal enabled or not. Automatic does not mean periodic here. It means sync can be done without it's clearly asked (Ex: When product is selected in the front end, or when product details export is requested). Triggers (single) synchronization to vidal if set to true. Restrictions :   - You should be from role 'ADMINISTRATOR' to change its value. Otherwise,     you can just set it from true to true to trigger a (single) vidal synchronization. ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isAutomaticVidalSyncEnabled")
  public @Nullable Boolean getIsAutomaticVidalSyncEnabled() {
    return isAutomaticVidalSyncEnabled;
  }

  @JsonProperty("isAutomaticVidalSyncEnabled")
  public void setIsAutomaticVidalSyncEnabled(@Nullable Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
  }

  public ProductCreationOrUpdateParameters barcodes(@Nullable Barcodes barcodes) {
    this.barcodes = barcodes;
    return this;
  }

  /**
   * Get barcodes
   * @return barcodes
   */
  @Valid 
  @Schema(name = "barcodes", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("barcodes")
  public @Nullable Barcodes getBarcodes() {
    return barcodes;
  }

  @JsonProperty("barcodes")
  public void setBarcodes(@Nullable Barcodes barcodes) {
    this.barcodes = barcodes;
  }

  public ProductCreationOrUpdateParameters name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  
  @Schema(name = "name", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("name")
  public @Nullable String getName() {
    return name;
  }

  @JsonProperty("name")
  public void setName(@Nullable String name) {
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
  
  @Schema(name = "shortName", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("shortName")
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
  
  @Schema(name = "dci", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("dci")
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
  @Valid @DecimalMin(value = "1") 
  @Schema(name = "unitWeight", description = "Weight of a single unit in grams", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("unitWeight")
  public JsonNullable<@DecimalMin(value = "1") BigDecimal> getUnitWeight() {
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
  @Valid 
  @Schema(name = "unitPrice", description = "Public price of the product", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("unitPrice")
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
  @Valid 
  @Schema(name = "manufacturerPrice", description = "Manufacturer price of the product", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("manufacturerPrice")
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
  
  @Schema(name = "typeId", description = "Product Type Identifier", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("typeId")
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
  
  @Schema(name = "secondaryTypeId", description = "Product Secondary Type Identifier", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("secondaryTypeId")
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
  
  @Schema(name = "refundRate", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("refundRate")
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
  
  @Schema(name = "laboratoryId", description = "Laboratory ID", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("laboratoryId")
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
  
  @Schema(name = "vatId", description = "VAT identifier", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("vatId")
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
  
  @Schema(name = "narcoticPrescription", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("narcoticPrescription")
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
  
  @Schema(name = "storageType", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("storageType")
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
  @Valid 
  @Schema(name = "marketStatus", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("marketStatus")
  public JsonNullable<ProductMarketStatus> getMarketStatus() {
    return marketStatus;
  }

  public void setMarketStatus(JsonNullable<ProductMarketStatus> marketStatus) {
    this.marketStatus = marketStatus;
  }

  public ProductCreationOrUpdateParameters status(@Nullable ProductStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @Valid 
  @Schema(name = "status", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("status")
  public @Nullable ProductStatus getStatus() {
    return status;
  }

  @JsonProperty("status")
  public void setStatus(@Nullable ProductStatus status) {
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
  @Valid 
  @Schema(name = "dispensationPlace", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("dispensationPlace")
  public JsonNullable<ProductDispensationPlace> getDispensationPlace() {
    return dispensationPlace;
  }

  public void setDispensationPlace(JsonNullable<ProductDispensationPlace> dispensationPlace) {
    this.dispensationPlace = dispensationPlace;
  }

  public ProductCreationOrUpdateParameters isOtc(@Nullable Boolean isOtc) {
    this.isOtc = isOtc;
    return this;
  }

  /**
   * Get isOtc
   * @return isOtc
   */
  
  @Schema(name = "isOtc", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isOtc")
  public @Nullable Boolean getIsOtc() {
    return isOtc;
  }

  @JsonProperty("isOtc")
  public void setIsOtc(@Nullable Boolean isOtc) {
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
  
  @Schema(name = "isDrugInSport", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("isDrugInSport")
  public JsonNullable<Boolean> getIsDrugInSport() {
    return isDrugInSport;
  }

  public void setIsDrugInSport(JsonNullable<Boolean> isDrugInSport) {
    this.isDrugInSport = isDrugInSport;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductCreationOrUpdateParameters productCreationOrUpdateParameters = (ProductCreationOrUpdateParameters) o;
    return equalsNullable(this.vidalPackageId, productCreationOrUpdateParameters.vidalPackageId) &&
        Objects.equals(this.isAutomaticVidalSyncEnabled, productCreationOrUpdateParameters.isAutomaticVidalSyncEnabled) &&
        Objects.equals(this.barcodes, productCreationOrUpdateParameters.barcodes) &&
        Objects.equals(this.name, productCreationOrUpdateParameters.name) &&
        equalsNullable(this.shortName, productCreationOrUpdateParameters.shortName) &&
        equalsNullable(this.dci, productCreationOrUpdateParameters.dci) &&
        equalsNullable(this.unitWeight, productCreationOrUpdateParameters.unitWeight) &&
        equalsNullable(this.unitPrice, productCreationOrUpdateParameters.unitPrice) &&
        equalsNullable(this.manufacturerPrice, productCreationOrUpdateParameters.manufacturerPrice) &&
        equalsNullable(this.typeId, productCreationOrUpdateParameters.typeId) &&
        equalsNullable(this.secondaryTypeId, productCreationOrUpdateParameters.secondaryTypeId) &&
        equalsNullable(this.refundRate, productCreationOrUpdateParameters.refundRate) &&
        equalsNullable(this.laboratoryId, productCreationOrUpdateParameters.laboratoryId) &&
        equalsNullable(this.vatId, productCreationOrUpdateParameters.vatId) &&
        equalsNullable(this.narcoticPrescription, productCreationOrUpdateParameters.narcoticPrescription) &&
        equalsNullable(this.storageType, productCreationOrUpdateParameters.storageType) &&
        equalsNullable(this.marketStatus, productCreationOrUpdateParameters.marketStatus) &&
        Objects.equals(this.status, productCreationOrUpdateParameters.status) &&
        equalsNullable(this.dispensationPlace, productCreationOrUpdateParameters.dispensationPlace) &&
        Objects.equals(this.isOtc, productCreationOrUpdateParameters.isOtc) &&
        equalsNullable(this.isDrugInSport, productCreationOrUpdateParameters.isDrugInSport);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(vidalPackageId), isAutomaticVidalSyncEnabled, barcodes, name, hashCodeNullable(shortName), hashCodeNullable(dci), hashCodeNullable(unitWeight), hashCodeNullable(unitPrice), hashCodeNullable(manufacturerPrice), hashCodeNullable(typeId), hashCodeNullable(secondaryTypeId), hashCodeNullable(refundRate), hashCodeNullable(laboratoryId), hashCodeNullable(vatId), hashCodeNullable(narcoticPrescription), hashCodeNullable(storageType), hashCodeNullable(marketStatus), status, hashCodeNullable(dispensationPlace), isOtc, hashCodeNullable(isDrugInSport));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

