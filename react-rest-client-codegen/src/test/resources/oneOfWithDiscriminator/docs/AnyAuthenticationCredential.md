
# AnyAuthenticationCredential


## Properties

Name | Type
------------ | -------------
`grantType` | string
`login` | string
`password` | string
`refreshToken` | string

## Example

```typescript
import type { AnyAuthenticationCredential } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "grantType": null,
  "login": null,
  "password": null,
  "refreshToken": null,
} satisfies AnyAuthenticationCredential

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as AnyAuthenticationCredential
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


