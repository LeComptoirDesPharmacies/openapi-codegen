# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.search_user_feature_api_base import BaseSearchUserFeatureApi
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
from typing import Any


router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.get(
    "/users/features",
    responses={
        200: {"description": "Features found"},
        403: {"description": "Access denied"},
    },
    tags=["searchUserFeature"],
    summary="Get features relatives to an user",
    response_model_by_alias=True,
)
async def get_user_features(
    request: Request,
) -> None:
    if not BaseSearchUserFeatureApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseSearchUserFeatureApi.subclasses[0]().get_user_features(context, )
