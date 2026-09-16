# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.search_product_proscription_api_base import BaseSearchProductProscriptionApi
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
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.paginated_product_proscriptions import PaginatedProductProscriptions
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.get(
    "/products/{productId}/proscriptions",
    responses={
        200: {"model": PaginatedProductProscriptions, "description": "successful operation"},
        400: {"model": RestError, "description": "Bad Request"},
        403: {"description": "Access denied"},
        404: {"description": "Product not found"},
    },
    tags=["SearchProductProscription"],
    summary="Get product proscriptions",
    response_model_by_alias=True,
)
async def get_product_proscriptions(
    request: Request,
    productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")] = Path(..., description="The id of the product concerned by the request")
,
    order_by: Annotated[Optional[StrictStr], Field(description="Sort by")] = Query('BATCH:asc', description="Sort by", alias="orderBy")
,
    p: Annotated[Optional[Annotated[int, Field(strict=True, ge=0)]], Field(description="Page number to search for (start at 0)")] = Query(None, description="Page number to search for (start at 0)", alias="p", ge=0)
,
    pp: Annotated[Optional[Annotated[int, Field(le=50, strict=True, ge=1)]], Field(description="Number of proscriptions per page")] = Query(None, description="Number of proscriptions per page", alias="pp", ge=1, le=50)
,
    token_bearerAuth: TokenModel = Security(
        get_token_bearerAuth
    ),
) -> PaginatedProductProscriptions:
    if not BaseSearchProductProscriptionApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, token_bearerAuth=token_bearerAuth,)
    return await BaseSearchProductProscriptionApi.subclasses[0]().get_product_proscriptions(context, productId, order_by, p, pp)
