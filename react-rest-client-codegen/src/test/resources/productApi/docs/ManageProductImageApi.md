# ManageProductImageApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createProductImage**](ManageProductImageApi.md#createproductimage) | **POST** /products/{productId}/images | Upload one or more images |
| [**deleteProductImage**](ManageProductImageApi.md#deleteproductimage) | **DELETE** /products/{productId}/images/{imageId} | Remove product\&#39;s image |



## createProductImage

> createProductImage(productId, images)

Upload one or more images

### Example

```ts
import {
  Configuration,
  ManageProductImageApi,
} from 'openApiClient';
import type { CreateProductImageRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductImageApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // Array<File> | File to upload related to image type (Max 10 Mo) (optional)
    images: [new Blob(['example file content'], { type: 'application/octet-stream' })],
  } satisfies CreateProductImageRequest;

  try {
    const data = await api.createProductImage(body);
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
| **images** | `Array<File>` | File to upload related to image type (Max 10 Mo) | [Optional] |

### Return type

`void` (Empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: `multipart/form-data`
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | successful operation |  -  |
| **404** | No product found |  -  |
| **403** | Bad request |  -  |
| **413** | Image too large maximum allowed is 10 MB |  -  |
| **415** | Wrong media type |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## deleteProductImage

> deleteProductImage(productId, imageId)

Remove product\&#39;s image

### Example

```ts
import {
  Configuration,
  ManageProductImageApi,
} from 'openApiClient';
import type { DeleteProductImageRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductImageApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // number | The id of the product image concerned by the request
    imageId: 789,
  } satisfies DeleteProductImageRequest;

  try {
    const data = await api.deleteProductImage(body);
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

`void` (Empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | successful operation |  -  |
| **404** | No product found |  -  |
| **403** | Access denied |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

