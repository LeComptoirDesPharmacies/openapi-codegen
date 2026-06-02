
# PaginatedObject

An object which is not complete (only a specific page is available)

## Properties

Name | Type
------------ | -------------
`metadata` | [PagingMetadata](PagingMetadata.md)

## Example

```typescript
import type { PaginatedObject } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "metadata": null,
} satisfies PaginatedObject

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as PaginatedObject
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


