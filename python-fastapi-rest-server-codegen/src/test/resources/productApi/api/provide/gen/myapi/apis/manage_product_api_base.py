# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.product import Product
from api.provide.gen.myapi.models.product_creation_or_update_parameters import ProductCreationOrUpdateParameters
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.models.update_vidal_package_parameters import UpdateVidalPackageParameters
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseManageProductApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseManageProductApi.subclasses = BaseManageProductApi.subclasses + (cls,)
    async def update_product(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        product_creation_or_update_parameters: Annotated[ProductCreationOrUpdateParameters, Field(description="Modifications to apply")],
    ) -> Product:
        """Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type """
        ...


    async def create_product(
        self,
        context,
        product_creation_or_update_parameters: Annotated[ProductCreationOrUpdateParameters, Field(description="Product to add")],
    ) -> Product:
        """Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId """
        ...


    async def set_product_vidal_package(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        update_vidal_package_parameters: Optional[UpdateVidalPackageParameters],
    ) -> None:
        ...
