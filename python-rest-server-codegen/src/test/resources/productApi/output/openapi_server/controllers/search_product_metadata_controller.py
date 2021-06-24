import connexion
import six

from openapi_server.models.product_secondary_type import ProductSecondaryType  # noqa: E501
from openapi_server.models.product_type import ProductType  # noqa: E501
from openapi_server.models.rest_error import RestError  # noqa: E501
from openapi_server import util
from api.server.product.controllers import search_product_metadata_controller_impl;





def get_product_secondary_types():  # noqa: E501
    """Get product secondary types

     # noqa: E501


    :rtype: List[ProductSecondaryType]
    """

    return search_product_metadata_controller_impl.get_product_secondary_types()




def get_product_types():  # noqa: E501
    """Get product types

     # noqa: E501


    :rtype: List[ProductType]
    """

    return search_product_metadata_controller_impl.get_product_types()

