from werkzeug.exceptions import Unauthorized
from api.server.gen.utils.token import decode_jwt


def info_from_bearerAuth(token):
    """
    Check and retrieve authentication information from custom bearer token.
    :param token Token provided by Authorization header
    :type token: str
    :return: Decoded token information or None if token is invalid
    :rtype: dict | None
    """

    try:
        return decode_jwt(token)
    except Exception as ex:
        raise Unauthorized(str(ex))


