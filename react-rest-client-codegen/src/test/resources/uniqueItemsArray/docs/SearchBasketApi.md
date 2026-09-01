# SearchBasketApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getBasket**](SearchBasketApi.md#getbasket) | **GET** /baskets/{basketId} | Get a basket |



## getBasket

> Basket getBasket(basketId)

Get a basket

### Example

```ts
import {
  Configuration,
  SearchBasketApi,
} from 'openApiClient';
import type { GetBasketRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new SearchBasketApi();

  const body = {
    // number
    basketId: 56,
  } satisfies GetBasketRequest;

  try {
    const data = await api.getBasket(body);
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
| **basketId** | `number` |  | [Defaults to `undefined`] |

### Return type

[**Basket**](Basket.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **404** | Not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

