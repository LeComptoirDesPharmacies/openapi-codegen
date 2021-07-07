import connexion
import six

from api.server.gen.openapi_server.models.product import Product  # noqa: E501
from api.server.gen.openapi_server.models.product_creation_or_update_parameters import ProductCreationOrUpdateParameters  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server.models.update_vidal_package_parameters import UpdateVidalPackageParameters  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import manage_product_controller_impl;
from api.server.gen.utils.token import create_context_from_request
import api.server.gen.utils.context as Context




def create_product(product_creation_or_update_parameters):  # noqa: E501
    """Create product from product form

    Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId  # noqa: E501

    :param product_creation_or_update_parameters: Product to add
    :type product_creation_or_update_parameters: dict | bytes

    :rtype: Product
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))

    if connexion.request.is_json:
        product_creation_or_update_parameters = ProductCreationOrUpdateParameters.from_dict(connexion.request.get_json())  # noqa: E501

    return manage_product_controller_impl.create_product(context, product_creation_or_update_parameters)






def set_product_vidal_package(product_id, update_vidal_package_parameters=None):  # noqa: E501
    """Synchronize product against vidal id

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param update_vidal_package_parameters: 
    :type update_vidal_package_parameters: dict | bytes

    :rtype: None
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))

    if connexion.request.is_json:
        update_vidal_package_parameters = UpdateVidalPackageParameters.from_dict(connexion.request.get_json())  # noqa: E501

    return manage_product_controller_impl.set_product_vidal_package(context, product_id, update_vidal_package_parameters)






def update_product(product_id, product_creation_or_update_parameters):  # noqa: E501
    """Update product from product form

    Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type  # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param product_creation_or_update_parameters: Modifications to apply
    :type product_creation_or_update_parameters: dict | bytes

    :rtype: Product
    """

    # Get decoded token from request and Store in context
    context = create_context_from_request(connexion.request.headers.get('Authorization'))

    if connexion.request.is_json:
        product_creation_or_update_parameters = ProductCreationOrUpdateParameters.from_dict(connexion.request.get_json())  # noqa: E501

    return manage_product_controller_impl.update_product(context, product_id, product_creation_or_update_parameters)



