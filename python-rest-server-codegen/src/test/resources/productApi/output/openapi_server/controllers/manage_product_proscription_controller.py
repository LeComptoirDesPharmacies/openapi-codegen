import connexion
import six

from api.server.gen.openapi_server.models.product_proscription import ProductProscription  # noqa: E501
from api.server.gen.openapi_server.models.product_proscription_creation_parameters import ProductProscriptionCreationParameters  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import manage_product_proscription_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def create_product_proscription(product_id, product_proscription_creation_parameters=None):  # noqa: E501
    """Create a product proscription

    **! WARNING !** this method can change the status of one or more sales-offers  # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param product_proscription_creation_parameters: 
    :type product_proscription_creation_parameters: dict | bytes

    :rtype: ProductProscription
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))

    if connexion.request.is_json:
        product_proscription_creation_parameters = ProductProscriptionCreationParameters.from_dict(connexion.request.get_json())  # noqa: E501

    return manage_product_proscription_controller_impl.create_product_proscription(context, product_id, product_proscription_creation_parameters)






def delete_product_proscription(product_id, proscription_id):  # noqa: E501
    """Delete this product proscription

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param proscription_id: The id of the product proscription
    :type proscription_id: int

    :rtype: None
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return manage_product_proscription_controller_impl.delete_product_proscription(context, product_id, proscription_id)



