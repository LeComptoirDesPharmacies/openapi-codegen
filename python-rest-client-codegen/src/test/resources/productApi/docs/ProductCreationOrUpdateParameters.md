# ProductCreationOrUpdateParameters


## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**vidal_package_id** | **int, none_type** | Set vidal package id of product. If vidalPackageId is set:   - Product will be created/synchronized from vidal data.   - More fields can be added to override data (after sync) If vidalPackageId is not set:   - Given product is created/updated without vidal sync Restrictions :   - You should be from role &#39;ADMINISTRATOR&#39; to update it.  | [optional] 
**is_automatic_vidal_sync_enabled** | **bool** | Set automatic synchronization to vidal enabled or not. Automatic does not mean periodic here. It means sync can be done without it&#39;s clearly asked (Ex: When product is selected in the front end, or when product details export is requested). Triggers (single) synchronization to vidal if set to true. Restrictions :   - You should be from role &#39;ADMINISTRATOR&#39; to change its value. Otherwise,     you can just set it from true to true to trigger a (single) vidal synchronization.  | [optional] 
**barcodes** | [**Barcodes**](Barcodes.md) |  | [optional] 
**name** | **str** |  | [optional] 
**short_name** | **str, none_type** |  | [optional] 
**dci** | **str, none_type** |  | [optional] 
**unit_weight** | **float, none_type** | Weight of a single unit in grams | [optional] 
**unit_price** | **float, none_type** | Public price of the product | [optional] 
**manufacturer_price** | **float, none_type** | Manufacturer price of the product | [optional] 
**type_id** | **str, none_type** | Product Type Identifier | [optional] 
**secondary_type_id** | **str, none_type** | Product Secondary Type Identifier | [optional] 
**refund_rate** | **str, none_type** |  | [optional] 
**laboratory_id** | **int, none_type** | Laboratory ID | [optional] 
**vat_id** | **str, none_type** | VAT identifier | [optional] 
**narcotic_prescription** | **bool, none_type** |  | [optional] 
**storage_type** | **str, none_type** |  | [optional] 
**market_status** | **bool, date, datetime, dict, float, int, list, str, none_type** |  | [optional] 
**status** | [**ProductStatus**](ProductStatus.md) |  | [optional] 
**dispensation_place** | **bool, date, datetime, dict, float, int, list, str, none_type** |  | [optional] 
**is_otc** | **bool** |  | [optional] 
**is_drug_in_sport** | **bool, none_type** |  | [optional] 
**any string name** | **bool, date, datetime, dict, float, int, list, str, none_type** | any string name can be used but the value must be the correct type | [optional]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


