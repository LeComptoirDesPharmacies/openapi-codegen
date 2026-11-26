# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from api.provide.gen.myapi.models.any_factory import AnyFactory
from api.provide.gen.myapi.models.any_payment import AnyPayment


class BaseFactoryApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseFactoryApi.subclasses = BaseFactoryApi.subclasses + (cls,)
    async def create_factory(
        self,
        context,
        any_factory: AnyFactory,
    ) -> AnyPayment:
        ...
