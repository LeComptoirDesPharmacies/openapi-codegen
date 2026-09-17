
# Notification


## Properties

Name | Type
------------ | -------------
`name` | string
`readableName` | string
`subject` | string
`content` | string
`notificationSendings` | [Array&lt;NotificationSending&gt;](NotificationSending.md)

## Example

```typescript
import type { Notification } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "name": null,
  "readableName": null,
  "subject": null,
  "content": null,
  "notificationSendings": null,
} satisfies Notification

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as Notification
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


