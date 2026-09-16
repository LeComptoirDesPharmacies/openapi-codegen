# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt
from typing import Any, List
from typing_extensions import Annotated
from api.provide.gen.myapi.models.image import Image
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseSearchProductImageApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseSearchProductImageApi.subclasses = BaseSearchProductImageApi.subclasses + (cls,)
    async def get_product_images(
        self,
        context,
        productId: int,
    ) -> List[Image]:
        ...


    async def get_product_image(
        self,
        context,
        productId: int,
        imageId: int,
    ) -> Image:
        ...
