# SearchProductImageApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProductImage**](SearchProductImageApi.md#getproductimage) | **GET** /products/{productId}/images/{imageId} | Return product\&#39;s images |
| [**getProductImages**](SearchProductImageApi.md#getproductimages) | **GET** /products/{productId}/images | Return product\&#39;s images |



## getProductImage

> Image getProductImage(productId, imageId)

Return product\&#39;s images

### Example

```ts
import {
  Configuration,
  SearchProductImageApi,
} from 'openApiClient';
import type { GetProductImageRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductImageApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // number | The id of the product image concerned by the request
    imageId: 789,
  } satisfies GetProductImageRequest;

  try {
    const data = await api.getProductImage(body);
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
| **imageId** | `number` | The id of the product image concerned by the request | [Defaults to `undefined`] |

### Return type

[**Image**](Image.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## getProductImages

> Array&lt;Image&gt; getProductImages(productId)

Return product\&#39;s images

### Example

```ts
import {
  Configuration,
  SearchProductImageApi,
} from 'openApiClient';
import type { GetProductImagesRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductImageApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
  } satisfies GetProductImagesRequest;

  try {
    const data = await api.getProductImages(body);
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

### Return type

[**Array&lt;Image&gt;**](Image.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

