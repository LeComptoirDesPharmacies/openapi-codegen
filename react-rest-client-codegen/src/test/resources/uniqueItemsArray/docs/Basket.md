
# Basket


## Properties

Name | Type
------------ | -------------
`id` | number
`items` | [Set&lt;BasketItem&gt;](BasketItem.md)
`tags` | Set&lt;string&gt;
`owners` | [Set&lt;BasketItem&gt;](BasketItem.md)

## Example

```typescript
import type { Basket } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "id": null,
  "items": null,
  "tags": null,
  "owners": null,
} satisfies Basket

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as Basket
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


