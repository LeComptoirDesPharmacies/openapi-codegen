# coding: utf-8

from typing import Dict, List  # noqa: F401
import importlib
import pkgutil

from api.provide.gen.myapi.apis.auth_api_base import BaseAuthApi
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
from pydantic import Field
from typing import Any
from typing_extensions import Annotated
from api.provide.gen.myapi.models.any_authentication_credential import AnyAuthenticationCredential


router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.post(
    "/token",
    responses={
        200: {"description": "Session created"},
    },
    tags=["auth"],
    summary="Create a new session",
    response_model_by_alias=True,
)
async def login(
    request: Request,
    any_authentication_credential: Annotated[AnyAuthenticationCredential, Field(description="Credentials to use in order to create the session")] = Body(..., description="Credentials to use in order to create the session", examples=[{"login": "example@example.fr", "password": "mymagicpassword", "grantType": "password"}])
,
) -> None:
    """"""
    if not BaseAuthApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseAuthApi.subclasses[0]().login(context, any_authentication_credential)
