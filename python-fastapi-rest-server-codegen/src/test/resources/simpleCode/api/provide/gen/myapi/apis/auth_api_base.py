# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt, StrictStr
from typing import Any, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.credential import Credential


class BaseAuthApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseAuthApi.subclasses = BaseAuthApi.subclasses + (cls,)
    async def login(
        self,
        context,
        credential: Annotated[Credential, Field(description="Credentials to use in order to create the session")],
    ) -> str:
        """"""
        ...


    async def logout(
        self,
        context,
        sessionId: Annotated[StrictInt, Field(description="Session id to delete")],
        authorization: Optional[StrictStr],
    ) -> None:
        """"""
        ...
