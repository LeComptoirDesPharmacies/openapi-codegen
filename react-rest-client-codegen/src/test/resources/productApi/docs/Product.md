
# Product


## Properties

Name | Type
------------ | -------------
`anyType` | any
`id` | number
`vidalPackage` | [VidalPackageLink](VidalPackageLink.md)
`isAutomaticVidalSyncEnabled` | boolean
`barcodes` | [Barcodes](Barcodes.md)
`name` | string
`shortName` | string
`dci` | string
`unitWeight` | number
`unitPrice` | number
`manufacturerPrice` | number
`type` | [ProductType](ProductType.md)
`secondaryType` | [ProductSecondaryType](ProductSecondaryType.md)
`laboratory` | [LaboratoryLink](LaboratoryLink.md)
`vat` | [Vat](Vat.md)
`narcoticPrescription` | boolean
`storageType` | string
`status` | [ProductStatus](ProductStatus.md)
`marketStatus` | [ProductMarketStatus](ProductMarketStatus.md)
`dispensationPlace` | [ProductDispensationPlace](ProductDispensationPlace.md)
`isOtc` | boolean
`isDrugInSport` | boolean
`images` | [HttpLink](HttpLink.md)
`createdAt` | Date
`statistics` | [Statistics](Statistics.md)
`restricted` | boolean
`proscriptions` | [HttpLink](HttpLink.md)

## Example

```typescript
import type { Product } from 'openApiClient'

// TODO: Update the object below with actual values
const example = {
  "anyType": null,
  "id": null,
  "vidalPackage": null,
  "isAutomaticVidalSyncEnabled": null,
  "barcodes": null,
  "name": null,
  "shortName": null,
  "dci": null,
  "unitWeight": null,
  "unitPrice": null,
  "manufacturerPrice": null,
  "type": null,
  "secondaryType": null,
  "laboratory": null,
  "vat": null,
  "narcoticPrescription": null,
  "storageType": null,
  "status": null,
  "marketStatus": null,
  "dispensationPlace": null,
  "isOtc": null,
  "isDrugInSport": null,
  "images": null,
  "createdAt": null,
  "statistics": null,
  "restricted": null,
  "proscriptions": null,
} satisfies Product

console.log(example)

// Convert the instance to a JSON string
const exampleJSON: string = JSON.stringify(example)
console.log(exampleJSON)

// Parse the JSON string back to an object
const exampleParsed = JSON.parse(exampleJSON) as Product
console.log(exampleParsed)
```

[[Back to top]](#) [[Back to API list]](../README.md#api-endpoints) [[Back to Model list]](../README.md#models) [[Back to README]](../README.md)


