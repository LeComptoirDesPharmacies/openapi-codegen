# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictStr
from typing import Any, List, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.sale_offer_status import SaleOfferStatus


class BaseSearchSaleOfferApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseSearchSaleOfferApi.subclasses = BaseSearchSaleOfferApi.subclasses + (cls,)
    async def get_sale_offers(
        self,
        context,
        st_eq: Annotated[Optional[List[SaleOfferStatus]], Field(description="Filter on status to include in the search (can be given multiple time which result in a OR condition)")],
    ) -> str:
        """"""
        ...


    async def get_sale_offers_by_status(
        self,
        context,
        saleOfferStatus: SaleOfferStatus,
    ) -> None:
        ...
