
# PaginatedProductProscriptions


## Properties

Name | Type
------------ | -------------
`metadata` | [PagingMetadata](PagingMetadata.md)
`records` | [Array&lt;ProductProscription&gt;](ProductProscription.md)

## Example

```typescript
import type { PaginatedProductProscriptions } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "metadata": null,
  "records": null,
} satisfies PaginatedProductProscriptions

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as PaginatedProductProscriptions
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


