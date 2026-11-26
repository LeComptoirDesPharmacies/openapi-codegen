# AnyFactory


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | **str** |  | 
**product_id** | **int** |  | [optional] 
**sale_offer_id** | **int** |  | [optional] 

## Example

```python
from gen.client.models.any_factory import AnyFactory

# TODO update the JSON string below
json = "{}"
# create an instance of AnyFactory from a JSON string
any_factory_instance = AnyFactory.from_json(json)
# print the JSON string representation of the object
print(AnyFactory.to_json())

# convert the object into a dict
any_factory_dict = any_factory_instance.to_dict()
# create an instance of AnyFactory from a dict
any_factory_from_dict = AnyFactory.from_dict(any_factory_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


