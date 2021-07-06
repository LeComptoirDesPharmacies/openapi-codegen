import connexion
import six

from api.server.gen.openapi_server.models.product import Product  # noqa: E501
from api.server.gen.openapi_server.models.product_creation_or_update_parameters import ProductCreationOrUpdateParameters  # noqa: E501
from api.server.gen.openapi_server.models.rest_error import RestError  # noqa: E501
from api.server.gen.openapi_server.models.update_vidal_package_parameters import UpdateVidalPackageParameters  # noqa: E501
from api.server.gen.openapi_server import util
from api.server.product.controllers import manage_product_controller_impl;
from api.server.gen.utils.token import decode_jwt, get_token_from_request, validate_roles_and_capabilities




def create_product(product_creation_or_update_parameters):  # noqa: E501
    """Create product from product form

    Required parameters for creation of vidal synchronized product :  - vidalPackageId  Required parameters for creation of product from scratch :  - name  - barcodes  - dci  - laboratoryId  - unitWeight  - vatId  - unitPrice  - typeId  # noqa: E501

    :param product_creation_or_update_parameters: Product to add
    :type product_creation_or_update_parameters: dict | bytes

    :rtype: Product
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    if connexion.request.is_json:
        product_creation_or_update_parameters = ProductCreationOrUpdateParameters.from_dict(connexion.request.get_json())  # noqa: E501
    return manage_product_controller_impl.create_product(decoded_token, product_creation_or_update_parameters)




def set_product_vidal_package(product_id, update_vidal_package_parameters=None):  # noqa: E501
    """Synchronize product against vidal id

     # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param update_vidal_package_parameters: 
    :type update_vidal_package_parameters: dict | bytes

    :rtype: None
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    if connexion.request.is_json:
        update_vidal_package_parameters = UpdateVidalPackageParameters.from_dict(connexion.request.get_json())  # noqa: E501
    return manage_product_controller_impl.set_product_vidal_package(decoded_token, product_id, update_vidal_package_parameters)




def update_product(product_id, product_creation_or_update_parameters):  # noqa: E501
    """Update product from product form

    Administrator can update every fields (override allowed) Other users can only update the following fields if empty :   - unitWeight   - vat   - unitPrice   - type  # noqa: E501

    :param product_id: The id of the product concerned by the request
    :type product_id: int
    :param product_creation_or_update_parameters: Modifications to apply
    :type product_creation_or_update_parameters: dict | bytes

    :rtype: Product
    """

    # Get user token
    user_token = get_token_from_request(connexion.request.headers.get('Authorization'))

    # Check for roles and capabilities
    validate_roles_and_capabilities(user_token, connexion.request.endpoint)

    # Decode token
    decoded_token = decode_jwt(user_token)

    if connexion.request.is_json:
        product_creation_or_update_parameters = ProductCreationOrUpdateParameters.from_dict(connexion.request.get_json())  # noqa: E501
    return manage_product_controller_impl.update_product(decoded_token, product_id, product_creation_or_update_parameters)

