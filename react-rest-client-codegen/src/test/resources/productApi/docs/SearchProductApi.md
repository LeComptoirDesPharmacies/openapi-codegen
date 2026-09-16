# SearchProductApi

All URIs are relative to *https://api.lcdp.ovh/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getProduct**](SearchProductApi.md#getproduct) | **GET** /products/{productId} | Retrieve a product with ID |
| [**getProducts**](SearchProductApi.md#getproducts) | **GET** /products | Search for products with his name or status |
| [**testFreeAccess**](SearchProductApi.md#testfreeaccess) | **GET** /products/testFreeAccess | Test generation without bearer |



## getProduct

> Product getProduct(productId)

Retrieve a product with ID

### Example

```ts
import {
  Configuration,
  SearchProductApi,
} from 'openApiClient';
import type { GetProductRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductApi(config);

  const body = {
    // number | The id of the product concerned by the request
    productId: 789,
  } satisfies GetProductRequest;

  try {
    const data = await api.getProduct(body);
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

[**Product**](Product.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product found |  -  |
| **400** | Bad Request |  -  |
| **403** | Access denied |  -  |
| **404** | Product not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## getProducts

> PaginatedProducts getProducts(q, vidalPackageEq, stEq, ptEq, sptEq, labEq, sWaitingSaleOfferCountGte, orderBy, p, pp)

Search for products with his name or status

### Example

```ts
import {
  Configuration,
  SearchProductApi,
} from 'openApiClient';
import type { GetProductsRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new SearchProductApi(config);

  const body = {
    // string | Any field in the product contains \'q\' (optional)
    q: q_example,
    // number | Vidal package equal this one (optional)
    vidalPackageEq: 789,
    // Array<ProductStatus> | Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
    stEq: ...,
    // string | Product type to search on (optional)
    ptEq: ptEq_example,
    // string | Secondary product type to search on (optional)
    sptEq: sptEq_example,
    // Array<number> | Laboratory to search on (can be given multiple time which result in a OR condition) (optional)
    labEq: ...,
    // number | Waiting sale offers count greater than or equal (optional)
    sWaitingSaleOfferCountGte: 56,
    // 'NAME:asc' | 'NAME:desc' | 'BARCODES:asc' | 'BARCODES:desc' | 'UNIT_PRICE:asc' | 'UNIT_PRICE:desc' | 'TYPE:asc' | 'TYPE:desc' | 'VAT_VALUE:asc' | 'VAT_VALUE:desc' | 'LABORATORY_NAME:asc' | 'LABORATORY_NAME:desc' | 'UNIT_WEIGHT:asc' | 'UNIT_WEIGHT:desc' | 'STATUS:asc' | 'STATUS:desc' | 'CREATED_AT:desc' | 'CREATED_AT:asc' | Sort by (optional)
    orderBy: orderBy_example,
    // number | Page number to search for (start at 0) (optional)
    p: 56,
    // number | Number of user per page (optional)
    pp: 56,
  } satisfies GetProductsRequest;

  try {
    const data = await api.getProducts(body);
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
| **q** | `string` | Any field in the product contains \&#39;q\&#39; | [Optional] [Defaults to `undefined`] |
| **vidalPackageEq** | `number` | Vidal package equal this one | [Optional] [Defaults to `undefined`] |
| **stEq** | `Array<ProductStatus>` | Filter on status to include in the search (can be given multiple time which result in a OR condition) | [Optional] |
| **ptEq** | `string` | Product type to search on | [Optional] [Defaults to `undefined`] |
| **sptEq** | `string` | Secondary product type to search on | [Optional] [Defaults to `undefined`] |
| **labEq** | `Array<number>` | Laboratory to search on (can be given multiple time which result in a OR condition) | [Optional] |
| **sWaitingSaleOfferCountGte** | `number` | Waiting sale offers count greater than or equal | [Optional] [Defaults to `undefined`] |
| **orderBy** | `NAME:asc`, `NAME:desc`, `BARCODES:asc`, `BARCODES:desc`, `UNIT_PRICE:asc`, `UNIT_PRICE:desc`, `TYPE:asc`, `TYPE:desc`, `VAT_VALUE:asc`, `VAT_VALUE:desc`, `LABORATORY_NAME:asc`, `LABORATORY_NAME:desc`, `UNIT_WEIGHT:asc`, `UNIT_WEIGHT:desc`, `STATUS:asc`, `STATUS:desc`, `CREATED_AT:desc`, `CREATED_AT:asc` | Sort by | [Optional] [Defaults to `&#39;CREATED_AT:desc&#39;`] [Enum: NAME:asc, NAME:desc, BARCODES:asc, BARCODES:desc, UNIT_PRICE:asc, UNIT_PRICE:desc, TYPE:asc, TYPE:desc, VAT_VALUE:asc, VAT_VALUE:desc, LABORATORY_NAME:asc, LABORATORY_NAME:desc, UNIT_WEIGHT:asc, UNIT_WEIGHT:desc, STATUS:asc, STATUS:desc, CREATED_AT:desc, CREATED_AT:asc] |
| **p** | `number` | Page number to search for (start at 0) | [Optional] [Defaults to `undefined`] |
| **pp** | `number` | Number of user per page | [Optional] [Defaults to `undefined`] |

### Return type

[**PaginatedProducts**](PaginatedProducts.md)

### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Product\&#39;s list found |  -  |
| **403** | Access denied |  -  |
| **4XX** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


## testFreeAccess

> testFreeAccess()

Test generation without bearer

### Example

```ts
import {
  Configuration,
  SearchProductApi,
} from 'openApiClient';
import type { TestFreeAccessRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new SearchProductApi();

  try {
    const data = await api.testFreeAccess();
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

`void` (Empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Success |  -  |
| **403** | Access denied |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

