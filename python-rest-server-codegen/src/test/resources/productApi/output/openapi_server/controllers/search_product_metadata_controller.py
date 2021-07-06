import connexion
import six

from api.server.gen.openapi_server.models.product_secondary_type import ProductSecondaryType  # noqa: E501
from api.server.gen.openapi_server.models.product_type import ProductType  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_metadata_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




def get_product_secondary_types():  # noqa: E501
    """Get product secondary types

     # noqa: E501


    :rtype: List[ProductSecondaryType]
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_metadata_controller_impl.get_product_secondary_types(decoded_token)




def get_product_types():  # noqa: E501
    """Get product types

     # noqa: E501


    :rtype: List[ProductType]
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_metadata_controller_impl.get_product_types(decoded_token)

