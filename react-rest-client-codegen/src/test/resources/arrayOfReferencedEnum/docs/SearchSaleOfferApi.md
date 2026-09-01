# SearchSaleOfferApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getSaleOffers**](SearchSaleOfferApi.md#getsaleoffers) | **GET** /sale-offers | Search sale offers |
| [**getSaleOffersByStatus**](SearchSaleOfferApi.md#getsaleoffersbystatus) | **GET** /sale-offers/{saleOfferStatus} | Search sale offers by status |



## getSaleOffers

> string getSaleOffers(stEq)

Search sale offers



### Example

```ts
import {
  Configuration,
  SearchSaleOfferApi,
} from 'openApiClient';
import type { GetSaleOffersRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new SearchSaleOfferApi();

  const body = {
    // Array<SaleOfferStatus> | Filter on status to include in the search (can be given multiple time which result in a OR condition) (optional)
    stEq: ...,
  } satisfies GetSaleOffersRequest;

  try {
    const data = await api.getSaleOffers(body);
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
| **stEq** | `Array<SaleOfferStatus>` | Filter on status to include in the search (can be given multiple time which result in a OR condition) | [Optional] |

### Return type

**string**

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Session id created |  * authorization - Session token to use for future call <br>  |
| **405** | Invalid input |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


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

