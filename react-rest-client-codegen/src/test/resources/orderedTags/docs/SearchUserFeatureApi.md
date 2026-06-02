# SearchUserFeatureApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getUserFeatures**](SearchUserFeatureApi.md#getuserfeatures) | **GET** /users/features | Get features relatives to an user |



## getUserFeatures

> getUserFeatures()

Get features relatives to an user

### Example

```ts
import {
  Configuration,
  SearchUserFeatureApi,
} from 'openApiClient';
import type { GetUserFeaturesRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new SearchUserFeatureApi();

  try {
    const data = await api.getUserFeatures();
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
| **200** | Features found |  -  |
| **403** | Access denied |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

