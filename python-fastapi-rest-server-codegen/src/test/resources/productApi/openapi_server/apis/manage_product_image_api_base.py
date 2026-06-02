# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictBytes, StrictInt, StrictStr
from typing import Any, List, Optional, Tuple, Union
from typing_extensions import Annotated
from openapi_server.security_api import get_token_bearerAuth

class BaseManageProductImageApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseManageProductImageApi.subclasses = BaseManageProductImageApi.subclasses + (cls,)
    async def create_product_image(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        images: Annotated[Optional[Annotated[List[Union[StrictBytes, StrictStr, Tuple[StrictStr, StrictBytes]]], Field(min_length=1)]], Field(description="File to upload related to image type (Max 10 Mo)")],
    ) -> None:
        ...


    async def delete_product_image(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
        imageId: Annotated[StrictInt, Field(description="The id of the product image concerned by the request")],
    ) -> None:
        ...
