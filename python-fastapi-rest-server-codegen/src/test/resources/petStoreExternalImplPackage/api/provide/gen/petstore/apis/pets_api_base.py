# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictInt, StrictStr
from typing import Any, List, Optional
from typing_extensions import Annotated
from api.provide.gen.petstore.models.error import Error
from api.provide.gen.petstore.models.pet import Pet


class BasePetsApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BasePetsApi.subclasses = BasePetsApi.subclasses + (cls,)
    async def list_pets(
        self,
        context,
        limit: Annotated[Optional[StrictInt], Field(description="How many items to return at one time (max 100)")],
    ) -> List[Pet]:
        ...


    async def create_pets(
        self,
        context,
    ) -> None:
        ...


    async def show_pet_by_id(
        self,
        context,
        petId: Annotated[StrictStr, Field(description="The id of the pet to retrieve")],
    ) -> Pet:
        ...
