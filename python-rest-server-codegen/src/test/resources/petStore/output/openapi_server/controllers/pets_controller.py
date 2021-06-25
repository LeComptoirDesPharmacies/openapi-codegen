import connexion
import six

from openapi_server.models.error import Error  # noqa: E501
from openapi_server.models.pet import Pet  # noqa: E501
from openapi_server import util
from api.server.petstore.controllers import pets_controller_impl;
from openapi_server.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities





def create_pets():  # noqa: E501
    """Create a pet

     # noqa: E501


    :rtype: None
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return pets_controller_impl.create_pets(decoded_token)




def list_pets(limit=None):  # noqa: E501
    """List all pets

     # noqa: E501

    :param limit: How many items to return at one time (max 100)
    :type limit: int

    :rtype: List[Pet]
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return pets_controller_impl.list_pets(decoded_token, limit)




def show_pet_by_id(pet_id):  # noqa: E501
    """Info for a specific pet

     # noqa: E501

    :param pet_id: The id of the pet to retrieve
    :type pet_id: str

    :rtype: Pet
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return pets_controller_impl.show_pet_by_id(decoded_token, pet_id)

