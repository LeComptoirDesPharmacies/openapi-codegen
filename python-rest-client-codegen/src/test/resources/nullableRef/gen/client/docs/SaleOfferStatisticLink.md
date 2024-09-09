# SaleOfferStatisticLink


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**href** | **str** | Any URL that is using http or https protocol | 
**last_sale_date** | **datetime** | Date of the last sale which occurred for this sale offer | [optional] 
**number_of_sales** | **int** | Number of sale during lifespan of this sale offer | [optional] 
**sold_out_coefficient** | **float** | Sold out coefficient to factor with sale offer reamining quantity | [optional] 
**sold_out_threshold** | **float** | Threshold under which a sale offer will be considered as sold out soon, such as : soldOutSoon &#x3D; (soldOutCoefficient * remainingQuantity) &lt; soldOutThreshold  | [optional] 

## Example

```python
from gen.client.models.sale_offer_statistic_link import SaleOfferStatisticLink

# TODO update the JSON string below
json = "{}"
# create an instance of SaleOfferStatisticLink from a JSON string
sale_offer_statistic_link_instance = SaleOfferStatisticLink.from_json(json)
# print the JSON string representation of the object
print(SaleOfferStatisticLink.to_json())

# convert the object into a dict
sale_offer_statistic_link_dict = sale_offer_statistic_link_instance.to_dict()
# create an instance of SaleOfferStatisticLink from a dict
sale_offer_statistic_link_from_dict = SaleOfferStatisticLink.from_dict(sale_offer_statistic_link_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


