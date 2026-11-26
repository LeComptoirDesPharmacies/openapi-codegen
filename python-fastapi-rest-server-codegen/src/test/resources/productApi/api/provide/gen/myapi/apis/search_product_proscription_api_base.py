# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, field_validator
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.paginated_product_proscriptions import PaginatedProductProscriptions
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseSearchProductProscriptionApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseSearchProductProscriptionApi.subclasses = BaseSearchProductProscriptionApi.subclasses + (cls,)
    async def get_product_proscriptions(
        self,
        context,
        productId: Annotated[int, Field(description="The id of the product concerned by the request")],
        order_by: Annotated[Optional[str], Field(description="Sort by")],
        p: Annotated[Optional[Annotated[int, Field(ge=0)]], Field(description="Page number to search for (start at 0)")],
        pp: Annotated[Optional[Annotated[int, Field(le=50, ge=1)]], Field(description="Number of proscriptions per page")],
    ) -> PaginatedProductProscriptions:
        ...
