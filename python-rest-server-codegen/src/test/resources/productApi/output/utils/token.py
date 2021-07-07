import jwt
import os
from werkzeug.exceptions import Unauthorized, Forbidden
import api.server.gen.utils.context as Context

# Authentication constants
PUBLIC_KEY_ENV_VAR = 'LCDP_RSA_PUBLIC_KEY'
PUBLIC_KEY_HEADER = '-----BEGIN PUBLIC KEY-----\n'
PUBLIC_KEY_FOOTER = '\n-----END PUBLIC KEY-----'
PUBLIC_KEY = str.encode('{}{}{}'.format(PUBLIC_KEY_HEADER, os.getenv(PUBLIC_KEY_ENV_VAR), PUBLIC_KEY_FOOTER))
JWT_ALGORITHM = 'RS256'

# Restricted rights per end_point
flask_endpoint_to_restrict = {}


def get_token_from_request(request_token):
    return request_token.split(" ")[1]


def decode_jwt(token):
    try:
        return jwt.decode(str.encode(token), PUBLIC_KEY, algorithms=JWT_ALGORITHM)
    except Exception as ex:
        raise Unauthorized(str(ex))


def decode_token_from_request(request_token):
    user_token = get_token_from_request(request_token)
    return decode_jwt(user_token)


def validate_roles_and_capabilities(request_token, end_point):
    user_token = get_token_from_request(request_token)

    decoded_token = decode_jwt(user_token)

    exception_msg = "User does not have required {} for operation {}"
    expected_roles = flask_endpoint_to_restrict[end_point].get("roles", [])
    expected_capabilities = flask_endpoint_to_restrict[end_point].get("capabilities", [])
    if expected_roles and not decoded_token['role'] in expected_roles:
        raise Forbidden(exception_msg.format("roles", end_point))

    # Using '&' operator allow to check if two set have at least one common element. (See : https://www.geeksforgeeks.org/python-check-two-lists-least-one-element-common/)
    if expected_capabilities and not (set(expected_capabilities) & set(decoded_token['capabilities'])):
        raise Forbidden(exception_msg.format("capabilities", end_point))

def create_context_from_request(request_token):
    # Get decoded token from request
    decoded_token = get_token_from_request(request_token)
    # Return context according token
    return Context(decoded_token['id'], decoded_token['role'], decoded_token['capabilities'])