# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.manage_product_proscription_api_base import BaseManageProductProscriptionApi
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
from pydantic import Field, StrictInt
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.product_proscription import ProductProscription
from api.provide.gen.myapi.models.product_proscription_creation_parameters import ProductProscriptionCreationParameters
from api.provide.gen.myapi.models.rest_error import RestError
from api.provide.gen.myapi.security_api import get_token_bearerAuth

router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.post(
    "/products/{productId}/proscriptions",
    responses={
        200: {"model": ProductProscription, "description": "successful operation"},
        400: {"model": RestError, "description": "Bad Request"},
        403: {"description": "Access denied"},
        404: {"description": "Product or Batch not found"},
        409: {"description": "Proscription already exist"},
    },
    tags=["ManageProductProscription"],
    summary="Create a product proscription",
    response_model_by_alias=True,
)
async def create_product_proscription(
    request: Request,
    productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")] = Path(..., description="The id of the product concerned by the request")
,
    product_proscription_creation_parameters: Optional[ProductProscriptionCreationParameters] = Body(None, description="")
,
    token_bearerAuth: TokenModel = Security(
        get_token_bearerAuth
    ),
) -> ProductProscription:
    """**! WARNING !** this method can change the status of one or more sales-offers """
    if not BaseManageProductProscriptionApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, token_bearerAuth=token_bearerAuth,)
    return await BaseManageProductProscriptionApi.subclasses[0]().create_product_proscription(context, productId, product_proscription_creation_parameters)


@router.delete(
    "/products/{productId}/proscriptions/{proscriptionId}",
    responses={
        204: {"description": "successful operation"},
        400: {"model": RestError, "description": "Bad Request"},
        403: {"description": "Access denied"},
        404: {"description": "Product or Proscription Id not found"},
    },
    tags=["ManageProductProscription"],
    summary="Delete this product proscription",
    response_model_by_alias=True,
)
async def delete_product_proscription(
    request: Request,
    productId: Annotated[StrictInt, Field(description="The id of the product concerned by the request")] = Path(..., description="The id of the product concerned by the request")
,
    proscriptionId: Annotated[StrictInt, Field(description="The id of the product proscription")] = Path(..., description="The id of the product proscription")
,
    token_bearerAuth: TokenModel = Security(
        get_token_bearerAuth
    ),
) -> None:
    if not BaseManageProductProscriptionApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, token_bearerAuth=token_bearerAuth,)
    return await BaseManageProductProscriptionApi.subclasses[0]().delete_product_proscription(context, productId, proscriptionId)
