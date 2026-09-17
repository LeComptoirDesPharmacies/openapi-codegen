# SearchProductMetadataApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProductSecondaryTypes**](SearchProductMetadataApi.md#getproductsecondarytypes) | **GET** /products/secondary-types | Get product secondary types |
| [**getProductTypes**](SearchProductMetadataApi.md#getproducttypes) | **GET** /products/types | Get product types |



## getProductSecondaryTypes

> Array&lt;ProductSecondaryType&gt; getProductSecondaryTypes()

Get product secondary types

### Example

```ts
import {
  Configuration,
  SearchProductMetadataApi,
} from 'openApiClient';
import type { GetProductSecondaryTypesRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductMetadataApi(config);

  try {
    const data = await api.getProductSecondaryTypes();
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**Array&lt;ProductSecondaryType&gt;**](ProductSecondaryType.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product\&#39;s types found |  -  |
| **403** | Access denied |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## getProductTypes

> Array&lt;ProductType&gt; getProductTypes()

Get product types

### Example

```ts
import {
  Configuration,
  SearchProductMetadataApi,
} from 'openApiClient';
import type { GetProductTypesRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductMetadataApi(config);

  try {
    const data = await api.getProductTypes();
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**Array&lt;ProductType&gt;**](ProductType.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product\&#39;s types found |  -  |
| **403** | Access denied |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

