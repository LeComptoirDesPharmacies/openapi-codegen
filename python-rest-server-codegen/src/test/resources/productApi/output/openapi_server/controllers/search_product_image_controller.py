import connexion
import six

from api.server.gen.openapi_server.models.image import Image  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_image_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




def get_product_image(product_id, image_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param image_id: The id of the product image concerned by the request
    :type image_id: int

    :rtype: Image
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_image_controller_impl.get_product_image(decoded_token, product_id, image_id)




def get_product_images(product_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int

    :rtype: List[Image]
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_image_controller_impl.get_product_images(decoded_token, product_id)

