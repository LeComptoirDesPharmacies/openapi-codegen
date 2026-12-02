# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.factory_api_base import BaseFactoryApi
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

from api.provide.gen.myapi.models.any_factory import AnyFactory
from api.provide.gen.myapi.models.any_payment import AnyPayment

router = APIRouter(prefix="")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.post(
    "/factories",
    responses={
        200: {"model": AnyPayment, "description": "Factory created"},
    },
    tags=["factory"],
    response_model_by_alias=True,
)
async def create_factory(
    request: Request,
    any_factory: AnyFactory = Body(..., description="")
,
) -> AnyPayment:
    if not BaseFactoryApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseFactoryApi.subclasses[0]().create_factory(context, any_factory)
