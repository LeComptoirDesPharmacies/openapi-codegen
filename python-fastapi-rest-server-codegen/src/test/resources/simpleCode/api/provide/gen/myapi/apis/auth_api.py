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
from pydantic import Field, StrictInt, StrictStr
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.credential import Credential


router = APIRouter(prefix="/v1")

ns_pkg = api.provide.impl.myapi.controllers
for _, name, _ in pkgutil.iter_modules(ns_pkg.__path__, ns_pkg.__name__ + "."):
    importlib.import_module(name)


@router.post(
    "/session",
    responses={
        200: {"model": str, "description": "Session id created"},
        405: {"description": "Invalid input"},
    },
    tags=["auth"],
    summary="Create a new session",
    response_model_by_alias=True,
)
async def login(
    request: Request,
    credential: Annotated[Credential, Field(description="Credentials to use in order to create the session")] = Body(..., description="Credentials to use in order to create the session")
,
) -> str:
    """"""
    if not BaseAuthApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseAuthApi.subclasses[0]().login(context, credential)


@router.delete(
    "/session/{sessionId}",
    responses={
        400: {"description": "Invalid ID supplied"},
        404: {"description": "User not found"},
    },
    tags=["auth"],
    summary="Delete an existing session",
    response_model_by_alias=True,
)
async def logout(
    request: Request,
    sessionId: Annotated[StrictInt, Field(description="Session id to delete")] = Path(..., description="Session id to delete")
,
    authorization: Optional[StrictStr] = Header(None, description="")
,
) -> None:
    """"""
    if not BaseAuthApi.subclasses:
        raise HTTPException(status_code=500, detail="Not implemented")
    context = create_context(request, )
    return await BaseAuthApi.subclasses[0]().logout(context, sessionId, authorization)
