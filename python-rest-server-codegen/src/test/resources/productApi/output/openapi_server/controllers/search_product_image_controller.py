import connexion
import six

from openapi_server.models.image import Image  # noqa: E501
from openapi_server.models.rest_error import RestError  # noqa: E501
from openapi_server import util
from api.server.product.controllers import search_product_image_controller_impl;





def get_product_image(product_id, image_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param image_id: The id of the product image concerned by the request
    :type image_id: int

    :rtype: Image
    """

    return search_product_image_controller_impl.get_product_image(product_id, image_id)




def get_product_images(product_id):  # noqa: E501
    """Return product&#39;s images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int

    :rtype: List[Image]
    """

    return search_product_image_controller_impl.get_product_images(product_id)

