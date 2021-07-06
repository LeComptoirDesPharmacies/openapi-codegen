import connexion
import six

from api.server.gen.openapi_server.models.paginated_product_proscriptions import PaginatedProductProscriptions  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_proscription_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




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

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_proscription_controller_impl.get_product_proscriptions(decoded_token, product_id, order_by, p, pp)

