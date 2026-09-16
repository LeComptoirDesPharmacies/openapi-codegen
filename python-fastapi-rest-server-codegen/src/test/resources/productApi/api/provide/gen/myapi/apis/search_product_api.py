# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.search_product_api_base import BaseSearchProductApi
import api.provide.impl.myapi.controllers

from fastapi import (  # noqa: F401
    APIRouter,
    Body,
    Cookie,
    Depends,
    Form,
    Header,
    HTTPException,
    Path,
    Query,
    Request,
    Response,
    Security,
    status,
)
from api.provide.gen.myapi.context import create_context
from typing import Optional

from api.provide.gen.myapi.models.extra_models import TokenModel  # noqa: F401
from pydantic import Field, StrictInt, StrictStr, field_validator
from typing import Any, List, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.paginated_products import PaginatedProducts
from api.provide.gen.myapi.models.product import Product
from api.provide.gen.myapi.models.product_status import ProductStatus
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.get(
    "/products/testFreeAccess",
    responses={
        200: {"description": "Success"},
        403: {"description": "Access denied"},
    },
    tags=["SearchProduct"],
    summary="Test generation without bearer",
    response_model_by_alias=True,
)
async def test_free_access(
    request: Request,
) -> None:
    if not BaseSearchProductApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseSearchProductApi.subclasses[0]().test_free_access(context, )


@router.get(
    "/products/{productId}",
    responses={
        200: {"model": Product, "description": "Product found"},
        400: {"model": RestError, "description": "Bad Request"},
        403: {"description": "Access denied"},
        404: {"description": "Product not found"},
    },
    tags=["SearchProduct"],
    summary="Retrieve a product with ID",
    response_model_by_alias=True,
)
async def get_product(
    request: Request,
    productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")] = Path(..., description="The id of the product concerned by the request")
,
    token_bearerAuth: TokenModel = Security(
        get_token_bearerAuth
    ),
) -> Product:
    if not BaseSearchProductApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, token_bearerAuth=token_bearerAuth,)
    return await BaseSearchProductApi.subclasses[0]().get_product(context, productId)


@router.get(
    "/products",
    responses={
        200: {"model": PaginatedProducts, "description": "Product&#39;s list found"},
        403: {"description": "Access denied"},
        4XX: {"model": RestError, "description": "Bad Request"},
    },
    tags=["SearchProduct"],
    summary="Search for products with his name or status",
    response_model_by_alias=True,
)
async def get_products(
    request: Request,
    q: Annotated[Optional[StrictStr], Field(description="Any field in the product contains 'q'")] = Query(None, description="Any field in the product contains &#39;q&#39;", alias="q")
,
    vidal_package_eq: Annotated[Optional[StrictInt], Field(description="Vidal package equal this one")] = Query(None, description="Vidal package equal this one", alias="vidalPackage[eq]")
,
    st_eq: Annotated[Optional[List[ProductStatus]], Field(description="Filter on status to include in the search (can be given multiple time which result in a OR condition)")] = Query(None, description="Filter on status to include in the search (can be given multiple time which result in a OR condition)", alias="st[eq]")
,
    pt_eq: Annotated[Optional[StrictStr], Field(description="Product type to search on")] = Query(None, description="Product type to search on", alias="pt[eq]")
,
    spt_eq: Annotated[Optional[StrictStr], Field(description="Secondary product type to search on")] = Query(None, description="Secondary product type to search on", alias="spt[eq]")
,
    lab_eq: Annotated[Optional[List[StrictInt]], Field(description="Laboratory to search on (can be given multiple time which result in a OR condition)")] = Query(None, description="Laboratory to search on (can be given multiple time which result in a OR condition)", alias="lab[eq]")
,
    s_waiting_sale_offer_count_gte: Annotated[Optional[StrictInt], Field(description="Waiting sale offers count greater than or equal")] = Query(None, description="Waiting sale offers count greater than or equal", alias="sWaitingSaleOfferCount[gte]")
,
    order_by: Annotated[Optional[StrictStr], Field(description="Sort by")] = Query('CREATED_AT:desc', description="Sort by", alias="orderBy")
,
    p: Annotated[Optional[Annotated[int, Field(strict=True, ge=0)]], Field(description="Page number to search for (start at 0)")] = Query(None, description="Page number to search for (start at 0)", alias="p", ge=0)
,
    pp: Annotated[Optional[Annotated[int, Field(le=50, strict=True, ge=1)]], Field(description="Number of user per page")] = Query(None, description="Number of user per page", alias="pp", ge=1, le=50)
,
    token_bearerAuth: TokenModel = Security(
        get_token_bearerAuth
    ),
) -> PaginatedProducts:
    if not BaseSearchProductApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, token_bearerAuth=token_bearerAuth,)
    return await BaseSearchProductApi.subclasses[0]().get_products(context, q, vidal_package_eq, st_eq, pt_eq, spt_eq, lab_eq, s_waiting_sale_offer_count_gte, order_by, p, pp)
