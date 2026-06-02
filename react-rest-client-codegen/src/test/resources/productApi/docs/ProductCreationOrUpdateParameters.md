
# ProductCreationOrUpdateParameters


## Properties

Name | Type
------------ | -------------
`vidalPackageId` | number
`isAutomaticVidalSyncEnabled` | boolean
`barcodes` | [Barcodes](Barcodes.md)
`name` | string
`shortName` | string
`dci` | string
`unitWeight` | number
`unitPrice` | number
`manufacturerPrice` | number
`typeId` | string
`secondaryTypeId` | string
`refundRate` | string
`laboratoryId` | number
`vatId` | string
`narcoticPrescription` | boolean
`storageType` | string
`marketStatus` | [ProductMarketStatus](ProductMarketStatus.md)
`status` | [ProductStatus](ProductStatus.md)
`dispensationPlace` | [ProductDispensationPlace](ProductDispensationPlace.md)
`isOtc` | boolean
`isDrugInSport` | boolean

## Example

```typescript
import type { ProductCreationOrUpdateParameters } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "vidalPackageId": null,
  "isAutomaticVidalSyncEnabled": null,
  "barcodes": null,
  "name": null,
  "shortName": null,
  "dci": null,
  "unitWeight": null,
  "unitPrice": null,
  "manufacturerPrice": null,
  "typeId": null,
  "secondaryTypeId": null,
  "refundRate": null,
  "laboratoryId": null,
  "vatId": null,
  "narcoticPrescription": null,
  "storageType": null,
  "marketStatus": null,
  "status": null,
  "dispensationPlace": null,
  "isOtc": null,
  "isDrugInSport": null,
} satisfies ProductCreationOrUpdateParameters

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as ProductCreationOrUpdateParameters
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


