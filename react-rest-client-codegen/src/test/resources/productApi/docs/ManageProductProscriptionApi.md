# ManageProductProscriptionApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createProductProscription**](ManageProductProscriptionApi.md#createproductproscription) | **POST** /products/{productId}/proscriptions | Create a product proscription |
| [**deleteProductProscription**](ManageProductProscriptionApi.md#deleteproductproscription) | **DELETE** /products/{productId}/proscriptions/{proscriptionId} | Delete this product proscription |



## createProductProscription

> ProductProscription createProductProscription(productId, productProscriptionCreationParameters)

Create a product proscription

**! WARNING !** this method can change the status of one or more sales-offers 

### Example

```ts
import {
  Configuration,
  ManageProductProscriptionApi,
} from 'openApiClient';
import type { CreateProductProscriptionRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductProscriptionApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // ProductProscriptionCreationParameters (optional)
    productProscriptionCreationParameters: ...,
  } satisfies CreateProductProscriptionRequest;

  try {
    const data = await api.createProductProscription(body);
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
| **productProscriptionCreationParameters** | [ProductProscriptionCreationParameters](ProductProscriptionCreationParameters.md) |  | [Optional] |

### Return type

[**ProductProscription**](ProductProscription.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: `application/json`
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **400** | Bad Request |  -  |
| **403** | Access denied |  -  |
| **404** | Product or Batch not found |  -  |
| **409** | Proscription already exist |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## deleteProductProscription

> deleteProductProscription(productId, proscriptionId)

Delete this product proscription

### Example

```ts
import {
  Configuration,
  ManageProductProscriptionApi,
} from 'openApiClient';
import type { DeleteProductProscriptionRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductProscriptionApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // number | The id of the product proscription
    proscriptionId: 789,
  } satisfies DeleteProductProscriptionRequest;

  try {
    const data = await api.deleteProductProscription(body);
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
| **proscriptionId** | `number` | The id of the product proscription | [Defaults to `undefined`] |

### Return type

`void` (Empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | successful operation |  -  |
| **400** | Bad Request |  -  |
| **403** | Access denied |  -  |
| **404** | Product or Proscription Id not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

