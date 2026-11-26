
# AnyPayment


## Properties

Name | Type
------------ | -------------
`type` | [PaymentType](PaymentType.md)
`cardNumber` | string
`iban` | string

## Example

```typescript
import type { AnyPayment } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "type": null,
  "cardNumber": null,
  "iban": null,
} satisfies AnyPayment

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as AnyPayment
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


