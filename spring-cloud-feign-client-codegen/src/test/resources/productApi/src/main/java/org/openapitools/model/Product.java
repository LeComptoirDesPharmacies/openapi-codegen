package org.openapitools.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.openapitools.model.Barcodes;
import org.openapitools.model.HttpLink;
import org.openapitools.model.LaboratoryLink;
import org.openapitools.model.ProductDispensationPlace;
import org.openapitools.model.ProductMarketStatus;
import org.openapitools.model.ProductSecondaryType;
import org.openapitools.model.ProductStatus;
import org.openapitools.model.ProductType;
import org.openapitools.model.Statistics;
import org.openapitools.model.Vat;
import org.openapitools.model.VidalPackageLink;
import org.springframework.format.annotation.DateTimeFormat;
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
 * Product
 */

@Generated(value = "fr.lcdp.codegen.SpringCloudFeignClientCodegen", comments = "Generator version: 7.26.0")
public class Product {

  private JsonNullable<Object> anyType = JsonNullable.<Object>undefined();

  private @Nullable Long id;

  private JsonNullable<VidalPackageLink> vidalPackage = JsonNullable.<VidalPackageLink>undefined();

  private @Nullable Boolean isAutomaticVidalSyncEnabled;

  private @Nullable Barcodes barcodes;

  private @Nullable String name;

  private JsonNullable<String> shortName = JsonNullable.<String>undefined();

  private JsonNullable<String> dci = JsonNullable.<String>undefined();

  private JsonNullable<@DecimalMin(value = "1") BigDecimal> unitWeight = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> unitPrice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<BigDecimal> manufacturerPrice = JsonNullable.<BigDecimal>undefined();

  private JsonNullable<ProductType> type = JsonNullable.<ProductType>undefined();

  private JsonNullable<ProductSecondaryType> secondaryType = JsonNullable.<ProductSecondaryType>undefined();

  private JsonNullable<LaboratoryLink> laboratory = JsonNullable.<LaboratoryLink>undefined();

  private JsonNullable<Vat> vat = JsonNullable.<Vat>undefined();

  private JsonNullable<Boolean> narcoticPrescription = JsonNullable.<Boolean>undefined();

  private JsonNullable<String> storageType = JsonNullable.<String>undefined();

  private JsonNullable<ProductStatus> status = JsonNullable.<ProductStatus>undefined();

  private JsonNullable<ProductMarketStatus> marketStatus = JsonNullable.<ProductMarketStatus>undefined();

  private JsonNullable<ProductDispensationPlace> dispensationPlace = JsonNullable.<ProductDispensationPlace>undefined();

  private @Nullable Boolean isOtc;

  private JsonNullable<Boolean> isDrugInSport = JsonNullable.<Boolean>undefined();

  private @Nullable HttpLink images;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private @Nullable OffsetDateTime createdAt;

  private @Nullable Statistics statistics;

  private @Nullable Boolean restricted;

  private @Nullable HttpLink proscriptions;

  public Product anyType(Object anyType) {
    this.anyType = JsonNullable.of(anyType);
    return this;
  }

  /**
   * Get anyType
   * @return anyType
   */
  
  @Schema(name = "anyType", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("anyType")
  public JsonNullable<Object> getAnyType() {
    return anyType;
  }

  public void setAnyType(JsonNullable<Object> anyType) {
    this.anyType = anyType;
  }

  public Product id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
   */
  
  @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public @Nullable Long getId() {
    return id;
  }

  @JsonProperty("id")
  public void setId(@Nullable Long id) {
    this.id = id;
  }

  public Product vidalPackage(VidalPackageLink vidalPackage) {
    this.vidalPackage = JsonNullable.of(vidalPackage);
    return this;
  }

  /**
   * Get vidalPackage
   * @return vidalPackage
   */
  @Valid 
  @Schema(name = "vidalPackage", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("vidalPackage")
  public JsonNullable<VidalPackageLink> getVidalPackage() {
    return vidalPackage;
  }

  public void setVidalPackage(JsonNullable<VidalPackageLink> vidalPackage) {
    this.vidalPackage = vidalPackage;
  }

  public Product isAutomaticVidalSyncEnabled(@Nullable Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
    return this;
  }

  /**
   * Indicates if automatic synchronization to vidal is enabled
   * @return isAutomaticVidalSyncEnabled
   */
  
  @Schema(name = "isAutomaticVidalSyncEnabled", description = "Indicates if automatic synchronization to vidal is enabled", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("isAutomaticVidalSyncEnabled")
  public @Nullable Boolean getIsAutomaticVidalSyncEnabled() {
    return isAutomaticVidalSyncEnabled;
  }

  @JsonProperty("isAutomaticVidalSyncEnabled")
  public void setIsAutomaticVidalSyncEnabled(@Nullable Boolean isAutomaticVidalSyncEnabled) {
    this.isAutomaticVidalSyncEnabled = isAutomaticVidalSyncEnabled;
  }

  public Product barcodes(@Nullable Barcodes barcodes) {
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

  public Product name(@Nullable String name) {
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

  public Product shortName(String shortName) {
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

  public Product dci(String dci) {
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

  public Product unitWeight(BigDecimal unitWeight) {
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

  public Product unitPrice(BigDecimal unitPrice) {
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

  public Product manufacturerPrice(BigDecimal manufacturerPrice) {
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

  public Product type(ProductType type) {
    this.type = JsonNullable.of(type);
    return this;
  }

  /**
   * Get type
   * @return type
   */
  @Valid 
  @Schema(name = "type", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("type")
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
   */
  @Valid 
  @Schema(name = "secondaryType", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("secondaryType")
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
   */
  @Valid 
  @Schema(name = "laboratory", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("laboratory")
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
   */
  @Valid 
  @Schema(name = "vat", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("vat")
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
   */
  
  @Schema(name = "narcoticPrescription", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("narcoticPrescription")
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
   */
  
  @Schema(name = "storageType", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("storageType")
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
   */
  @Valid 
  @Schema(name = "status", requiredMode = Schema.RequiredMode.NOT_REQUIRED, nullable = true)
  @JsonProperty("status")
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

  public Product dispensationPlace(ProductDispensationPlace dispensationPlace) {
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

  public Product isOtc(@Nullable Boolean isOtc) {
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

  public Product isDrugInSport(Boolean isDrugInSport) {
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

  public Product images(@Nullable HttpLink images) {
    this.images = images;
    return this;
  }

  /**
   * Get images
   * @return images
   */
  @Valid 
  @Schema(name = "images", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("images")
  public @Nullable HttpLink getImages() {
    return images;
  }

  @JsonProperty("images")
  public void setImages(@Nullable HttpLink images) {
    this.images = images;
  }

  public Product createdAt(@Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * Creation date of this product
   * @return createdAt
   */
  @Valid 
  @Schema(name = "createdAt", description = "Creation date of this product", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("createdAt")
  public @Nullable OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  @JsonProperty("createdAt")
  public void setCreatedAt(@Nullable OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public Product statistics(@Nullable Statistics statistics) {
    this.statistics = statistics;
    return this;
  }

  /**
   * Get statistics
   * @return statistics
   */
  @Valid 
  @Schema(name = "statistics", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("statistics")
  public @Nullable Statistics getStatistics() {
    return statistics;
  }

  @JsonProperty("statistics")
  public void setStatistics(@Nullable Statistics statistics) {
    this.statistics = statistics;
  }

  public Product restricted(@Nullable Boolean restricted) {
    this.restricted = restricted;
    return this;
  }

  /**
   * If True, can only be sold by LABORATORY. If False, it can be sold by anyone.
   * @return restricted
   */
  
  @Schema(name = "restricted", description = "If True, can only be sold by LABORATORY. If False, it can be sold by anyone.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("restricted")
  public @Nullable Boolean getRestricted() {
    return restricted;
  }

  @JsonProperty("restricted")
  public void setRestricted(@Nullable Boolean restricted) {
    this.restricted = restricted;
  }

  public Product proscriptions(@Nullable HttpLink proscriptions) {
    this.proscriptions = proscriptions;
    return this;
  }

  /**
   * Get proscriptions
   * @return proscriptions
   */
  @Valid 
  @Schema(name = "proscriptions", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("proscriptions")
  public @Nullable HttpLink getProscriptions() {
    return proscriptions;
  }

  @JsonProperty("proscriptions")
  public void setProscriptions(@Nullable HttpLink proscriptions) {
    this.proscriptions = proscriptions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Product product = (Product) o;
    return equalsNullable(this.anyType, product.anyType) &&
        Objects.equals(this.id, product.id) &&
        equalsNullable(this.vidalPackage, product.vidalPackage) &&
        Objects.equals(this.isAutomaticVidalSyncEnabled, product.isAutomaticVidalSyncEnabled) &&
        Objects.equals(this.barcodes, product.barcodes) &&
        Objects.equals(this.name, product.name) &&
        equalsNullable(this.shortName, product.shortName) &&
        equalsNullable(this.dci, product.dci) &&
        equalsNullable(this.unitWeight, product.unitWeight) &&
        equalsNullable(this.unitPrice, product.unitPrice) &&
        equalsNullable(this.manufacturerPrice, product.manufacturerPrice) &&
        equalsNullable(this.type, product.type) &&
        equalsNullable(this.secondaryType, product.secondaryType) &&
        equalsNullable(this.laboratory, product.laboratory) &&
        equalsNullable(this.vat, product.vat) &&
        equalsNullable(this.narcoticPrescription, product.narcoticPrescription) &&
        equalsNullable(this.storageType, product.storageType) &&
        equalsNullable(this.status, product.status) &&
        equalsNullable(this.marketStatus, product.marketStatus) &&
        equalsNullable(this.dispensationPlace, product.dispensationPlace) &&
        Objects.equals(this.isOtc, product.isOtc) &&
        equalsNullable(this.isDrugInSport, product.isDrugInSport) &&
        Objects.equals(this.images, product.images) &&
        Objects.equals(this.createdAt, product.createdAt) &&
        Objects.equals(this.statistics, product.statistics) &&
        Objects.equals(this.restricted, product.restricted) &&
        Objects.equals(this.proscriptions, product.proscriptions);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(anyType), id, hashCodeNullable(vidalPackage), isAutomaticVidalSyncEnabled, barcodes, name, hashCodeNullable(shortName), hashCodeNullable(dci), hashCodeNullable(unitWeight), hashCodeNullable(unitPrice), hashCodeNullable(manufacturerPrice), hashCodeNullable(type), hashCodeNullable(secondaryType), hashCodeNullable(laboratory), hashCodeNullable(vat), hashCodeNullable(narcoticPrescription), hashCodeNullable(storageType), hashCodeNullable(status), hashCodeNullable(marketStatus), hashCodeNullable(dispensationPlace), isOtc, hashCodeNullable(isDrugInSport), images, createdAt, statistics, restricted, proscriptions);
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
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

