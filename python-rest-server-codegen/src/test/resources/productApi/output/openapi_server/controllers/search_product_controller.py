import connexion
import six

from api.server.gen.openapi_server.models.paginated_products import PaginatedProducts  # noqa: E501
from api.server.gen.openapi_server.models.product import Product  # noqa: E501
from api.server.gen.openapi_server.models.product_status import ProductStatus  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




def get_product(product_id):  # noqa: E501
    """Retrieve a product with ID

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int

    :rtype: Product
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_controller_impl.get_product(decoded_token, product_id)




def get_products(q=None, vidal_package_eq=None, st_eq=None, pt_eq=None, spt_eq=None, lab_eq=None, s_waiting_sale_offer_count_gte=None, order_by=None, p=None, pp=None):  # noqa: E501
    """Search for products with his name or status

     # noqa: E501

    :param q: Any field in the product contains &#39;q&#39;
    :type q: str
    :param vidal_package_eq: Vidal package equal this one
    :type vidal_package_eq: int
    :param st_eq: Filter on status to include in the search (can be given multiple time which result in a OR condition)
    :param pt_eq: Product type to search on
    :type pt_eq: str
    :param spt_eq: Secondary product type to search on
    :type spt_eq: str
    :param lab_eq: Laboratory to search on (can be given multiple time which result in a OR condition)
    :param s_waiting_sale_offer_count_gte: Waiting sale offers count greater than or equal
    :type s_waiting_sale_offer_count_gte: int
    :param order_by: Sort by
    :type order_by: str
    :param p: Page number to search for (start at 0)
    :type p: int
    :param pp: Number of user per page
    :type pp: int

    :rtype: PaginatedProducts
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    return search_product_controller_impl.get_products(decoded_token, q, vidal_package_eq, st_eq, pt_eq, spt_eq, lab_eq, s_waiting_sale_offer_count_gte, order_by, p, pp)

