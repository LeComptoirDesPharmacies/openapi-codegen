# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.product_proscription import ProductProscription
from api.provide.gen.myapi.models.product_proscription_creation_parameters import ProductProscriptionCreationParameters
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseManageProductProscriptionApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseManageProductProscriptionApi.subclasses = BaseManageProductProscriptionApi.subclasses + (cls,)
    async def create_product_proscription(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        product_proscription_creation_parameters: Optional[ProductProscriptionCreationParameters],
    ) -> ProductProscription:
        """**! WARNING !** this method can change the status of one or more sales-offers """
        ...


    async def delete_product_proscription(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        proscriptionId: Annotated[StrictInt, Field(description="The id of the product proscription")],
    ) -> None:
        ...
