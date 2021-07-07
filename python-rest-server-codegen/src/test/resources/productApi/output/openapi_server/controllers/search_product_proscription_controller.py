import connexion
import six

from api.server.gen.openapi_server.models.paginated_product_proscriptions import PaginatedProductProscriptions  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_proscription_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def get_product_proscriptions(product_id, order_by=None, p=None, pp=None):  # noqa: E501
    """Get product proscriptions

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param order_by: Sort by
    :type order_by: str
    :param p: Page number to search for (start at 0)
    :type p: int
    :param pp: Number of proscriptions per page
    :type pp: int

    :rtype: PaginatedProductProscriptions
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return search_product_proscription_controller_impl.get_product_proscriptions(context, product_id, order_by, p, pp)



