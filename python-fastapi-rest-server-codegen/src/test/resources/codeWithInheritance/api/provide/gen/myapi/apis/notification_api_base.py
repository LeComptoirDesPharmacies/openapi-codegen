# coding: utf-8

from typing import ClassVar, Dict, List, Tuple  # noqa: F401
from typing import Optional

from pydantic import Field, StrictStr
from typing import Any, List, Optional
from typing_extensions import Annotated
from api.provide.gen.myapi.models.notification_sending import NotificationSending


class BaseNotificationApi:
    subclasses: ClassVar[Tuple] = ()

    def __init_subclass__(cls, **kwargs):
        super().__init_subclass__(**kwargs)
        BaseNotificationApi.subclasses = BaseNotificationApi.subclasses + (cls,)
    async def get_notifications(
        self,
        context,
        authorization: Optional[StrictStr],
        number: Annotated[Optional[Annotated[int, Field(le=10, strict=True, ge=1)]], Field(description="Number of notifications")],
        page: Annotated[Optional[Annotated[int, Field(le=10, strict=True, ge=1)]], Field(description="Page number to search for")],
    ) -> List[NotificationSending]:
        """"""
        ...
