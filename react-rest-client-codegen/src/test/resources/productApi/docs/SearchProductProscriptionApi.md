# SearchProductProscriptionApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProductProscriptions**](SearchProductProscriptionApi.md#getproductproscriptions) | **GET** /products/{productId}/proscriptions | Get product proscriptions |



## getProductProscriptions

> PaginatedProductProscriptions getProductProscriptions(productId, orderBy, p, pp)

Get product proscriptions

### Example

```ts
import {
  Configuration,
  SearchProductProscriptionApi,
} from 'openApiClient';
import type { GetProductProscriptionsRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductProscriptionApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // 'BATCH:asc' | 'BATCH:desc' | 'CREATED_AT:asc' | 'CREATED_AT:desc' | Sort by (optional)
    orderBy: orderBy_example,
    // number | Page number to search for (start at 0) (optional)
    p: 56,
    // number | Number of proscriptions per page (optional)
    pp: 56,
  } satisfies GetProductProscriptionsRequest;

  try {
    const data = await api.getProductProscriptions(body);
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
| **productId** | `number` | The id of the product concerned by the request | [Defaults to `undefined`] |
| **orderBy** | `BATCH:asc`, `BATCH:desc`, `CREATED_AT:asc`, `CREATED_AT:desc` | Sort by | [Optional] [Defaults to `&#39;BATCH:asc&#39;`] [Enum: BATCH:asc, BATCH:desc, CREATED_AT:asc, CREATED_AT:desc] |
| **p** | `number` | Page number to search for (start at 0) | [Optional] [Defaults to `undefined`] |
| **pp** | `number` | Number of proscriptions per page | [Optional] [Defaults to `undefined`] |

### Return type

[**PaginatedProductProscriptions**](PaginatedProductProscriptions.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **400** | Bad Request |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

