import connexion
import six

from api.server.gen.openapi_server.models.image import Image  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_image_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def get_product_image(product_id, image_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param image_id: The id of the product image concerned by the request
    :type image_id: int

    :rtype: Image
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return search_product_image_controller_impl.get_product_image(context, product_id, image_id)






def get_product_images(product_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int

    :rtype: List[Image]
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return search_product_image_controller_impl.get_product_images(context, product_id)



