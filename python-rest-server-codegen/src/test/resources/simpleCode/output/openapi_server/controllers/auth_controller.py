import connexion
import six

from openapi_server.models.credential import Credential  # noqa: E501
from openapi_server import util
from api.server.openapi.controllers import auth_controller_impl;





def login(credential):  # noqa: E501
    """Create a new session

     # noqa: E501

    :param credential: Credentials to use in order to create the session
    :type credential: dict | bytes

    :rtype: str
    """

    if connexion.request.is_json:
        credential = Credential.from_dict(connexion.request.get_json())  # noqa: E501
    return auth_controller_impl.login(credential)




def logout(session_id, authorization=None):  # noqa: E501
    """Delete an existing session

     # noqa: E501

    :param session_id: Session id to delete
    :type session_id: int
    :param authorization: 
    :type authorization: str

    :rtype: None
    """

    return auth_controller_impl.logout(session_id, authorization)

