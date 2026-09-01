# AuthApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**login**](AuthApi.md#login) | **POST** /token | Create a new session |



## login

> login(anyAuthenticationCredential)

Create a new session



### Example

```ts
import {
  Configuration,
  AuthApi,
} from 'openApiClient';
import type { LoginRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new AuthApi();

  const body = {
    // AnyAuthenticationCredential | Credentials to use in order to create the session
    anyAuthenticationCredential: {"login":"example@example.fr","password":"mymagicpassword","grantType":"password"},
  } satisfies LoginRequest;

  try {
    const data = await api.login(body);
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
| **anyAuthenticationCredential** | [AnyAuthenticationCredential](AnyAuthenticationCredential.md) | Credentials to use in order to create the session | |

### Return type

`void` (Empty response body)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: `application/json`
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Session created |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

