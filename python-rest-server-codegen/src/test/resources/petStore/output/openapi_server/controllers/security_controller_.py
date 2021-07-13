import connexion
from werkzeug.exceptions import Unauthorized
from api.server.utils.token import decode_jwt, validate_roles_and_capabilities



