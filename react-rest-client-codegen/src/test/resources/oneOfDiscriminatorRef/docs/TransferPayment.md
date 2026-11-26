
# TransferPayment


## Properties

Name | Type
------------ | -------------
`type` | [PaymentType](PaymentType.md)
`iban` | string

## Example

```typescript
import type { TransferPayment } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "type": null,
  "iban": null,
} satisfies TransferPayment

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as TransferPayment
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


