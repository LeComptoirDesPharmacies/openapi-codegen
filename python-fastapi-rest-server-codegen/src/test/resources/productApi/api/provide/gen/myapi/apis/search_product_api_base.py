# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt, StrictStr, field_validator
from typing import Any, List, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.paginated_products import PaginatedProducts
from api.provide.gen.myapi.models.product import Product
from api.provide.gen.myapi.models.product_status import ProductStatus
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

class BaseSearchProductApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseSearchProductApi.subclasses = BaseSearchProductApi.subclasses + (cls,)
    async def test_free_access(
        self,
        context,
    ) -> None:
        ...


    async def get_product(
        self,
        context,
        productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")],
    ) -> Product:
        ...


    async def get_products(
        self,
        context,
        q: Annotated[Optional[StrictStr], Field(description="Any field in the product contains 'q'")],
        vidal_package_eq: Annotated[Optional[StrictInt], Field(description="Vidal package equal this one")],
        st_eq: Annotated[Optional[List[ProductStatus]], Field(description="Filter on status to include in the search (can be given multiple time which result in a OR condition)")],
        pt_eq: Annotated[Optional[StrictStr], Field(description="Product type to search on")],
        spt_eq: Annotated[Optional[StrictStr], Field(description="Secondary product type to search on")],
        lab_eq: Annotated[Optional[List[StrictInt]], Field(description="Laboratory to search on (can be given multiple time which result in a OR condition)")],
        s_waiting_sale_offer_count_gte: Annotated[Optional[StrictInt], Field(description="Waiting sale offers count greater than or equal")],
        order_by: Annotated[Optional[StrictStr], Field(description="Sort by")],
        p: Annotated[Optional[Annotated[int, Field(strict=True, ge=0)]], Field(description="Page number to search for (start at 0)")],
        pp: Annotated[Optional[Annotated[int, Field(le=50, strict=True, ge=1)]], Field(description="Number of user per page")],
    ) -> PaginatedProducts:
        ...
