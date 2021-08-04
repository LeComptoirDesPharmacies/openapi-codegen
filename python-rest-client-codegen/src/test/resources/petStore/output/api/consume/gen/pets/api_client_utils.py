from api.consume.gen.pets.configuration import Configuration
from api.consume.gen.pets.configuration_builder import ConfigurationBuilder
from api.consume.gen.pets.api_client import ApiClient
from api.consume.gen.pets.controllers.pets_api import PetsApi


api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
client = ApiClient(api_conf)

pets_api = PetsApi(client)


uris = { 
    PetsApi.create_pets: {'uri': '/pets', 'method': 'POST'}, 
    PetsApi.list_pets: {'uri': '/pets', 'method': 'GET'}, 
    PetsApi.show_pet_by_id: {'uri': '/pets/{petId}', 'method': 'GET'}
}

def forward_auth(headers):
    return None

def create_auth_settings(scheme, value):
    return None

def generate_url(_host, resource_path, path_params, api_client=None, collection_formats=None):
    if not api_client:
        api_client = client
    config = api_client.configuration

    # path parameters
    if path_params:
        path_params = api_client.sanitize_for_serialization(path_params)
        path_params = api_client.parameters_to_tuples(path_params,
                                                collection_formats)
        for k, v in path_params:
            # specified safe chars, encode everything
            resource_path = resource_path.replace(
                '{%s}' % k,
                quote(str(v), safe=config.safe_chars_for_path_param)
            )
    # request url
    if _host is None:
        return api_client.configuration.host + resource_path
    else:
        # use server/host defined in path or operation instead
        return _host + resource_path
