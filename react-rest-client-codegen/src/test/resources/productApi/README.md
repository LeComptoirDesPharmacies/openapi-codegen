# openApiClient@1.0.0

A TypeScript SDK client for the api.lcdp.ovh API.

## Usage

First, install the SDK from npm.

```bash
npm install openApiClient --save
```

Next, try it out.


```ts
import {
  Configuration,
  ManageProductApi,
} from 'openApiClient';
import type { CreateProductRequest } from 'openApiClient';

async function example() {
  console.log("🚀 Testing openApiClient SDK...");
  const config = new Configuration({ 
    // Configure HTTP bearer authorization: bearerAuth
    accessToken: "YOUR BEARER TOKEN",
  });
  const api = new ManageProductApi(config);

  const body = {
    // ProductCreationOrUpdateParameters | Product to add
    productCreationOrUpdateParameters: ...,
  } satisfies CreateProductRequest;

  try {
    const data = await api.createProduct(body);
    console.log(data);
  } catch (error) {
    console.error(error);
  }
}

// Run the test
example().catch(console.error);
```


## Documentation

### API Endpoints

All URIs are relative to *https://api.lcdp.ovh/v1*

| Class | Method | HTTP request | Description
| ----- | ------ | ------------ | -------------
*ManageProductApi* | [**createProduct**](docs/ManageProductApi.md#createproduct) | **POST** /products | Create product from product form
*ManageProductApi* | [**setProductVidalPackage**](docs/ManageProductApi.md#setproductvidalpackage) | **PUT** /products/{productId}/vidal-package | Synchronize product against vidal id
*ManageProductApi* | [**updateProduct**](docs/ManageProductApi.md#updateproduct) | **PATCH** /products/{productId} | Update product from product form
*ManageProductImageApi* | [**createProductImage**](docs/ManageProductImageApi.md#createproductimage) | **POST** /products/{productId}/images | Upload one or more images
*ManageProductImageApi* | [**deleteProductImage**](docs/ManageProductImageApi.md#deleteproductimage) | **DELETE** /products/{productId}/images/{imageId} | Remove product\&#39;s image
*ManageProductProscriptionApi* | [**createProductProscription**](docs/ManageProductProscriptionApi.md#createproductproscription) | **POST** /products/{productId}/proscriptions | Create a product proscription
*ManageProductProscriptionApi* | [**deleteProductProscription**](docs/ManageProductProscriptionApi.md#deleteproductproscription) | **DELETE** /products/{productId}/proscriptions/{proscriptionId} | Delete this product proscription
*SearchProductApi* | [**getProduct**](docs/SearchProductApi.md#getproduct) | **GET** /products/{productId} | Retrieve a product with ID
*SearchProductApi* | [**getProducts**](docs/SearchProductApi.md#getproducts) | **GET** /products | Search for products with his name or status
*SearchProductApi* | [**testFreeAccess**](docs/SearchProductApi.md#testfreeaccess) | **GET** /products/testFreeAccess | Test generation without bearer
*SearchProductImageApi* | [**getProductImage**](docs/SearchProductImageApi.md#getproductimage) | **GET** /products/{productId}/images/{imageId} | Return product\&#39;s images
*SearchProductImageApi* | [**getProductImages**](docs/SearchProductImageApi.md#getproductimages) | **GET** /products/{productId}/images | Return product\&#39;s images
*SearchProductMetadataApi* | [**getProductSecondaryTypes**](docs/SearchProductMetadataApi.md#getproductsecondarytypes) | **GET** /products/secondary-types | Get product secondary types
*SearchProductMetadataApi* | [**getProductTypes**](docs/SearchProductMetadataApi.md#getproducttypes) | **GET** /products/types | Get product types
*SearchProductProscriptionApi* | [**getProductProscriptions**](docs/SearchProductProscriptionApi.md#getproductproscriptions) | **GET** /products/{productId}/proscriptions | Get product proscriptions


### Models

- [Barcodes](docs/Barcodes.md)
- [HttpLink](docs/HttpLink.md)
- [Image](docs/Image.md)
- [ImageVersions](docs/ImageVersions.md)
- [LaboratoryLink](docs/LaboratoryLink.md)
- [PaginatedObject](docs/PaginatedObject.md)
- [PaginatedProductProscriptions](docs/PaginatedProductProscriptions.md)
- [PaginatedProducts](docs/PaginatedProducts.md)
- [PagingMetadata](docs/PagingMetadata.md)
- [Product](docs/Product.md)
- [ProductCreationOrUpdateParameters](docs/ProductCreationOrUpdateParameters.md)
- [ProductDispensationPlace](docs/ProductDispensationPlace.md)
- [ProductMarketStatus](docs/ProductMarketStatus.md)
- [ProductProscription](docs/ProductProscription.md)
- [ProductProscriptionCreationParameters](docs/ProductProscriptionCreationParameters.md)
- [ProductSecondaryType](docs/ProductSecondaryType.md)
- [ProductStatus](docs/ProductStatus.md)
- [ProductType](docs/ProductType.md)
- [RestError](docs/RestError.md)
- [Statistics](docs/Statistics.md)
- [UpdateVidalPackageParameters](docs/UpdateVidalPackageParameters.md)
- [Vat](docs/Vat.md)
- [VidalPackageLink](docs/VidalPackageLink.md)

### Authorization


Authentication schemes defined for the API:
<a id="bearerAuth"></a>
#### bearerAuth


- **Type**: HTTP Bearer Token authentication (JWT)

## About

This TypeScript SDK client supports the [Fetch API](https://fetch.spec.whatwg.org/)
and is automatically generated by the
[OpenAPI Generator](https://openapi-generator.tech) project:

- API version: `1.0.0`
- Package version: `1.0.0`
- Generator version: `7.25.0`
- Build package: `fr.lcdp.codegen.ReactRestClientCodegen`

The generated npm module supports the following:

- Environments
  * Node.js
  * Webpack
  * Browserify
- Language levels
  * ES5 - you must have a Promises/A+ library installed
  * ES6
- Module systems
  * CommonJS
  * ES6 module system


## Development

### Building

To build the TypeScript source code, you need to have Node.js and npm installed.
After cloning the repository, navigate to the project directory and run:

```bash
npm install
npm run build
```

### Publishing

Once you've built the package, you can publish it to npm:

```bash
npm publish
```

## License

[Apache 2.0](http://www.apache.org/licenses/LICENSE-2.0.html)
