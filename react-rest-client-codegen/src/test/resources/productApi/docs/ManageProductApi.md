# ManageProductApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createProduct**](ManageProductApi.md#createproduct) | **POST** /products | Create product from product form |
| [**setProductVidalPackage**](ManageProductApi.md#setproductvidalpackage) | **PUT** /products/{productId}/vidal-package | Synchronize product against vidal id |
| [**updateProduct**](ManageProductApi.md#updateproduct) | **PATCH** /products/{productId} | Update product from product form |



## createProduct

> Product createProduct(productCreationOrUpdateParameters)

Create product from product form

Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId 

### Example

```ts
import {
  Configuration,
  ManageProductApi,
} from 'openApiClient';
import type { CreateProductRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductApi(config);

  const body = {
    // ProductCreationOrUpdateParameters | Product to add
    productCreationOrUpdateParameters: ...,
  } satisfies CreateProductRequest;

  try {
    const data = await api.createProduct(body);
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
| **productCreationOrUpdateParameters** | [ProductCreationOrUpdateParameters](ProductCreationOrUpdateParameters.md) | Product to add | |

### Return type

[**Product**](Product.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: `application/json`
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **403** | Access denied |  -  |
| **409** | Product already exist |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## setProductVidalPackage

> setProductVidalPackage(productId, updateVidalPackageParameters)

Synchronize product against vidal id

### Example

```ts
import {
  Configuration,
  ManageProductApi,
} from 'openApiClient';
import type { SetProductVidalPackageRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // UpdateVidalPackageParameters (optional)
    updateVidalPackageParameters: ...,
  } satisfies SetProductVidalPackageRequest;

  try {
    const data = await api.setProductVidalPackage(body);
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
| **updateVidalPackageParameters** | [UpdateVidalPackageParameters](UpdateVidalPackageParameters.md) |  | [Optional] |

### Return type

`void` (Empty response body)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: `application/json`
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | successful operation |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## updateProduct

> Product updateProduct(productId, productCreationOrUpdateParameters)

Update product from product form

Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type 

### Example

```ts
import {
  Configuration,
  ManageProductApi,
} from 'openApiClient';
import type { UpdateProductRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
    // ProductCreationOrUpdateParameters | Modifications to apply
    productCreationOrUpdateParameters: ...,
  } satisfies UpdateProductRequest;

  try {
    const data = await api.updateProduct(body);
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
| **productCreationOrUpdateParameters** | [ProductCreationOrUpdateParameters](ProductCreationOrUpdateParameters.md) | Modifications to apply | |

### Return type

[**Product**](Product.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: `application/merge-patch+json`
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **400** | Bad Request |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |
| **409** | Product already exist |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

