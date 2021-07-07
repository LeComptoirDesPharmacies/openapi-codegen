import connexion
import six

from api.server.gen.openapi_server import util
from api.server.product.controllers import manage_product_image_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def create_product_image(product_id, images=None):  # noqa: E501
    """Upload one or more images

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param images: File to upload related to image type (Max 10 Mo)

    :rtype: None
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return manage_product_image_controller_impl.create_product_image(context, product_id, images)






def delete_product_image(product_id, image_id):  # noqa: E501
    """Remove product&#39;s image

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param image_id: The id of the product image concerned by the request
    :type image_id: int

    :rtype: None
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return manage_product_image_controller_impl.delete_product_image(context, product_id, image_id)



