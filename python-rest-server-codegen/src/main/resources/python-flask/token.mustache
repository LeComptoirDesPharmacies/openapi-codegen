import jwt
import os
from werkzeug.exceptions import Unauthorized, Forbidden

# Authentication constants
PUBLIC_KEY_ENV_VAR = 'LCDP_RSA_PUBLIC_KEY'
PUBLIC_KEY_HEADER = '-----BEGIN PUBLIC KEY-----\n'
PUBLIC_KEY_FOOTER = '\n-----END PUBLIC KEY-----'
PUBLIC_KEY = str.encode('{}{}{}'.format(PUBLIC_KEY_HEADER, os.getenv(PUBLIC_KEY_ENV_VAR), PUBLIC_KEY_FOOTER))
JWT_ALGORITHM = 'RS256'

def decode_jwt(token):
    try:
        return jwt.decode(str.encode(token), PUBLIC_KEY, algorithms=JWT_ALGORITHM)
    except Exception as ex:
        raise Unauthorized(str(ex))