from api.consume.gen.pets.configuration import Configuration
from api.consume.gen.pets.configuration_builder import ConfigurationBuilder
from api.consume.gen.pets.api_client import ApiClient
from api.consume.gen.pets.controllers.pets_api import PetsApi


api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
client = ApiClient(api_conf)

pets_api = PetsApi(client)


def forward_auth(headers):
    return None

def create_auth_settings(scheme, value):
    return None