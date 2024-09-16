from flask import request
import six

from openapi_server.models.session import Session  # noqa: E501
from openapi_server import util
from openapi_server.context import create_context
from impl import auth_controller




def get_session(context_, session_id):  # noqa: E501
    """get_session

     # noqa: E501

    :param session_id: The id of the session to retrieve
    :type session_id: str

    :rtype: Session
    """
    context = create_context(context_)


    return auth_controller.get_session(context, session_id)


