# gen.client.FactoryApi

All URIs are relative to *http://localhost*

Method | HTTP request | Description
------------- | ------------- | -------------
[**create_factory**](FactoryApi.md#create_factory) | **POST** /factories | 


# **create_factory**
> AnyPayment create_factory(any_factory)

### Example


```python
import gen.client
from gen.client.models.any_factory import AnyFactory
from gen.client.models.any_payment import AnyPayment
from gen.client.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to http://localhost
# See configuration.py for a list of all supported configuration parameters.
configuration = gen.client.Configuration(
    host = "http://localhost"
)


# Enter a context with an instance of the API client
with gen.client.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = gen.client.FactoryApi(api_client)
    any_factory = gen.client.AnyFactory() # AnyFactory | 

    try:
        api_response = api_instance.create_factory(any_factory)
        print("The response of FactoryApi->create_factory:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling FactoryApi->create_factory: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **any_factory** | [**AnyFactory**](AnyFactory.md)|  | 

### Return type

[**AnyPayment**](AnyPayment.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Factory created |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

