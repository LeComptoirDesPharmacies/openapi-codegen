# FactoryApi

All URIs are relative to *http://localhost*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createFactory**](FactoryApi.md#createfactory) | **POST** /factories |  |



## createFactory

> AnyPayment createFactory(anyFactory)



### Example

```ts
import {
  Configuration,
  FactoryApi,
} from 'openApiClient';
import type { CreateFactoryRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new FactoryApi();

  const body = {
    // AnyFactory
    anyFactory: ...,
  } satisfies CreateFactoryRequest;

  try {
    const data = await api.createFactory(body);
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **anyFactory** | [AnyFactory](AnyFactory.md) |  | |

### Return type

[**AnyPayment**](AnyPayment.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: `application/json`
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Factory created |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

