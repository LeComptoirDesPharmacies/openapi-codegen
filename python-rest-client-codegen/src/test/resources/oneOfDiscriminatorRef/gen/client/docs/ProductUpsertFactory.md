# ProductUpsertFactory


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | **str** |  | 
**product_id** | **int** |  | [optional] 

## Example

```python
from gen.client.models.product_upsert_factory import ProductUpsertFactory

# TODO update the JSON string below
json = "{}"
# create an instance of ProductUpsertFactory from a JSON string
product_upsert_factory_instance = ProductUpsertFactory.from_json(json)
# print the JSON string representation of the object
print(ProductUpsertFactory.to_json())

# convert the object into a dict
product_upsert_factory_dict = product_upsert_factory_instance.to_dict()
# create an instance of ProductUpsertFactory from a dict
product_upsert_factory_from_dict = ProductUpsertFactory.from_dict(product_upsert_factory_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


