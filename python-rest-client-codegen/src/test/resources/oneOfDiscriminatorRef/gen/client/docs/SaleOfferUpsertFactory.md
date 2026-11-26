# SaleOfferUpsertFactory


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | **str** |  | 
**sale_offer_id** | **int** |  | [optional] 

## Example

```python
from gen.client.models.sale_offer_upsert_factory import SaleOfferUpsertFactory

# TODO update the JSON string below
json = "{}"
# create an instance of SaleOfferUpsertFactory from a JSON string
sale_offer_upsert_factory_instance = SaleOfferUpsertFactory.from_json(json)
# print the JSON string representation of the object
print(SaleOfferUpsertFactory.to_json())

# convert the object into a dict
sale_offer_upsert_factory_dict = sale_offer_upsert_factory_instance.to_dict()
# create an instance of SaleOfferUpsertFactory from a dict
sale_offer_upsert_factory_from_dict = SaleOfferUpsertFactory.from_dict(sale_offer_upsert_factory_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


