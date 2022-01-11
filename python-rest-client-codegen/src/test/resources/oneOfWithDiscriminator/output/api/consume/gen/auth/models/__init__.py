# flake8: noqa

# import all models into this package
# if you have many models here with many references from one model to another this may
# raise a RecursionError
# to avoid this, import only the models that you directly need like:
# from from api.consume.gen.auth.model.pet import Pet
# or import this package, but before doing it, use:
# import sys
# sys.setrecursionlimit(n)

from api.consume.gen.auth.model.any_authentication_credential import AnyAuthenticationCredential
from api.consume.gen.auth.model.authentication_credential import AuthenticationCredential
from api.consume.gen.auth.model.login_credential import LoginCredential
from api.consume.gen.auth.model.login_credential_all_of import LoginCredentialAllOf
from api.consume.gen.auth.model.refresh_session_credential import RefreshSessionCredential
from api.consume.gen.auth.model.refresh_session_credential_all_of import RefreshSessionCredentialAllOf
