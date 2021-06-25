import connexion
import six

from openapi_server.models.credential import Credential  # noqa: E501
from openapi_server import util
from api.server.openapi.controllers import auth_controller_impl;
from openapi_server.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities





def login(credential):  # noqa: E501
    """Create a new session

     # noqa: E501

    :param credential: Credentials to use in order to create the session
    :type credential: dict | bytes

    :rtype: str
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    if connexion.request.is_json:
        credential = Credential.from_dict(connexion.request.get_json())  # noqa: E501
    return auth_controller_impl.login(decoded_token, credential)




def logout(session_id, authorization=None):  # noqa: E501
    """Delete an existing session

     # noqa: E501

    :param session_id: Session id to delete
    :type session_id: int
    :param authorization: 
    :type authorization: str

    :rtype: None
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return auth_controller_impl.logout(decoded_token, session_id, authorization)

