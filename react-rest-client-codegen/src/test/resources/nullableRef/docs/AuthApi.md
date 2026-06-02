# AuthApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getSessions**](AuthApi.md#getsessions) | **GET** /sessions |  |



## getSessions

> Array&lt;Session&gt; getSessions()



### Example

```ts
import {
  Configuration,
  AuthApi,
} from 'openApiClient';
import type { GetSessionsRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new AuthApi();

  try {
    const data = await api.getSessions();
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

[**Array&lt;Session&gt;**](Session.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Session |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

