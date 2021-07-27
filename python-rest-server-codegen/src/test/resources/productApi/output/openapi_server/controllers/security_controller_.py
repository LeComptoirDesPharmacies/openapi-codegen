import connexion
from werkzeug.exceptions import Unauthorized
from openapi_server.token import decode_jwt, validate_roles_and_capabilities


def info_from_bearerAuth(token):

    # Check for roles and capabilities
    validate_roles_and_capabilities(token, connexion.request.endpoint)

    try:
        # Return decoded token
        return {'decoded_token': decode_jwt(token), 'token': token}
    except Exception as ex:
        raise Unauthorized(str(ex))


