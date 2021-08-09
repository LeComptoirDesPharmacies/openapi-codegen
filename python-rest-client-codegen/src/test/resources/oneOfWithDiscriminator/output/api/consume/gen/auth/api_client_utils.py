from api.consume.gen.auth.configuration import Configuration
from api.consume.gen.auth.configuration_builder import ConfigurationBuilder
from api.consume.gen.auth.api_client import ApiClient
from api.consume.gen.auth.controllers.auth_api import AuthApi


api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
client = ApiClient(api_conf)

auth_api = AuthApi(client)


def forward_auth(headers):
    return None

def create_auth_settings(scheme, value):
    return None