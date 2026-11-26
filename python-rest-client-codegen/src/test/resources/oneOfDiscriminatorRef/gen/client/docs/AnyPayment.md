# AnyPayment


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**type** | [**PaymentType**](PaymentType.md) |  | 
**card_number** | **str** |  | [optional] 
**iban** | **str** |  | [optional] 

## Example

```python
from gen.client.models.any_payment import AnyPayment

# TODO update the JSON string below
json = "{}"
# create an instance of AnyPayment from a JSON string
any_payment_instance = AnyPayment.from_json(json)
# print the JSON string representation of the object
print(AnyPayment.to_json())

# convert the object into a dict
any_payment_dict = any_payment_instance.to_dict()
# create an instance of AnyPayment from a dict
any_payment_from_dict = AnyPayment.from_dict(any_payment_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


