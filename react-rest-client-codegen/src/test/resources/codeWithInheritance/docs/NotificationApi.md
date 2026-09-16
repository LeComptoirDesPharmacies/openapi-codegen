# NotificationApi

All URIs are relative to *https://api.lecomptoirdespharmacies.fr/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getNotifications**](NotificationApi.md#getnotifications) | **GET** /notification | Request all notifications |



## getNotifications

> Array&lt;NotificationSending&gt; getNotifications(authorization, number, page)

Request all notifications



### Example

```ts
import {
  Configuration,
  NotificationApi,
} from 'openApiClient';
import type { GetNotificationsRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const api = new NotificationApi();

  const body = {
    // string (optional)
    authorization: authorization_example,
    // number | Number of notifications (optional)
    number: 789,
    // number | Page number to search for (optional)
    page: 789,
  } satisfies GetNotificationsRequest;

  try {
    const data = await api.getNotifications(body);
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
| **authorization** | `string` |  | [Optional] [Defaults to `undefined`] |
| **number** | `number` | Number of notifications | [Optional] [Defaults to `undefined`] |
| **page** | `number` | Page number to search for | [Optional] [Defaults to `undefined`] |

### Return type

[**Array&lt;NotificationSending&gt;**](NotificationSending.md)

### Authorization

No authorization required

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: `application/json`


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | successful operation |  -  |
| **400** | Invalid ID supplied |  -  |
| **403** | Access denied |  -  |
| **405** | User not found |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)

