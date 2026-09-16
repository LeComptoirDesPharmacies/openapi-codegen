# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from typing import Any, List
from api.provide.gen.myapi.models.product_secondary_type import ProductSecondaryType
from api.provide.gen.myapi.models.product_type import ProductType
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseSearchProductMetadataApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseSearchProductMetadataApi.subclasses = BaseSearchProductMetadataApi.subclasses + (cls,)
    async def get_product_types(
        self,
        context,
    ) -> List[ProductType]:
        ...


    async def get_product_secondary_types(
        self,
        context,
    ) -> List[ProductSecondaryType]:
        ...
