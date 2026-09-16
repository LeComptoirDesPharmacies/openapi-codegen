# SearchSaleOfferApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getSaleOffersByStatus**](SearchSaleOfferApi.md#getsaleoffersbystatus) | **GET** /sale-offers/{saleOfferStatus} | Search sale offers by status |



## getSaleOffersByStatus

> getSaleOffersByStatus(saleOfferStatus)

Search sale offers by status

### Example

```ts
import {
  Configuration,
  SearchSaleOfferApi,
} from 'openApiClient';
import type { GetSaleOffersByStatusRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new SearchSaleOfferApi();

  const body = {
    // SaleOfferStatus
    saleOfferStatus: ...,
  } satisfies GetSaleOffersByStatusRequest;

  try {
    const data = await api.getSaleOffersByStatus(body);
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
| **saleOfferStatus** | `SaleOfferStatus` |  | [Defaults to `undefined`] [Enum: WAITING_FOR_PRODUCT, ENABLED, DISABLED, REFUSED, ARCHIVED, HOLIDAY, ASKING_FOR_INVOICE] |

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
| **400** | Bad Request |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

