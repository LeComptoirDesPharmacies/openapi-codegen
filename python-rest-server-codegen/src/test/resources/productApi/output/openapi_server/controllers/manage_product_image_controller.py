import connexion
import six

from api.server.gen.openapi_server import util
from api.server.product.controllers import manage_product_image_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




def create_product_image(product_id, images=None):  # noqa: E501
    """Upload one or more images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param images: File to upload related to image type (Max 10 Mo)

    :rtype: None
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return manage_product_image_controller_impl.create_product_image(decoded_token, product_id, images)




def delete_product_image(product_id, image_id):  # noqa: E501
    """Remove product&#39;s image

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param image_id: The id of the product image concerned by the request
    :type image_id: int

    :rtype: None
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return manage_product_image_controller_impl.delete_product_image(decoded_token, product_id, image_id)

