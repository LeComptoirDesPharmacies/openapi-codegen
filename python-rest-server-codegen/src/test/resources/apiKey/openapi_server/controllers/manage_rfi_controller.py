import connexion
import six

from openapi_server import util
from openapi_server.context import create_context
from impl import manage_rfi_controller




def create_rfi():  # noqa: E501
    """Contact form

     # noqa: E501


    :rtype: None
    """
    context = create_context()


    return manage_rfi_controller.create_rfi(context)


