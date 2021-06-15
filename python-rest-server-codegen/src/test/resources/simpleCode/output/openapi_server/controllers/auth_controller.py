import connexion
import six

from openapi_server.models.credential import Credential  # noqa: E501
from openapi_server import util


def login(credential):  # noqa: E501
    """Create a new session

     # noqa: E501

    :param credential: Credentials to use in order to create the session
    :type credential: dict | bytes

    :rtype: str
    """
    if connexion.request.is_json:
        credential = Credential.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def logout(session_id, authorization=None):  # noqa: E501
    """Delete an existing session

     # noqa: E501

    :param session_id: Session id to delete
    :type session_id: int
    :param authorization: 
    :type authorization: str

    :rtype: None
    """
    return 'do some magic!'
