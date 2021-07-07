import connexion
import six

from api.server.gen.openapi_server.models.product_secondary_type import ProductSecondaryType  # noqa: E501
from api.server.gen.openapi_server.models.product_type import ProductType  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import search_product_metadata_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def get_product_secondary_types():  # noqa: E501
    """Get product secondary types

     # noqa: E501


    :rtype: List[ProductSecondaryType]
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return search_product_metadata_controller_impl.get_product_secondary_types(context)






def get_product_types():  # noqa: E501
    """Get product types

     # noqa: E501


    :rtype: List[ProductType]
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))


    return search_product_metadata_controller_impl.get_product_types(context)



