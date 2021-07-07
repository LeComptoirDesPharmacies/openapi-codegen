import connexion
from werkzeug.exceptions import Unauthorized
from api.server.gen.utils.token import decode_jwt, validate_roles_and_capabilities


def info_from_bearerAuth(token):

    # Check for roles and capabilities
    validate_roles_and_capabilities(connexion.request.headers.get('Authorization'), connexion.request.endpoint)

    try:
        # Return decoded token
        return decode_jwt(token)
    except Exception as ex:
        raise Unauthorized(str(ex))




