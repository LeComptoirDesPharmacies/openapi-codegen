from api.consume.gen.pets.configuration import Configuration
from api.consume.gen.pets.configuration_builder import ConfigurationBuilder
from api.consume.gen.pets.api_client import ApiClient
from six.moves.urllib.parse import urlencode
from six.moves.urllib.parse import urlunsplit
from six.moves.urllib.parse import quote
from api.consume.gen.pets.controllers.pets_api import PetsApi



class CustomApiClient(ApiClient):
    SERVICE_NAME = 'Swagger Petstore'
    
    # PetsApi
    CREATE_PETS_URI = {'uri': '/pets', 'method': 'POST'}
    LIST_PETS_URI = {'uri': '/pets', 'method': 'GET'}
    SHOW_PET_BY_ID_URI = {'uri': '/pets/{petId}', 'method': 'GET'}

    def __init__(self, configuration=None, header_name=None, header_value=None, cookie=None, pool_threads=1):
        super().__init__(configuration, header_name, header_value, cookie, pool_threads)

    def forward_auth(self, headers):
        return None

    def create_auth_settings(self, scheme, value):
        return None

    def build_url(self, request, resource_path, path_params, query_params, collection_formats=None):
        host = self._get_host(request)
        return self._generate_url(host, resource_path['uri'], path_params, query_params, collection_formats)

    def _generate_url(self, _host, resource_path, path_params, query_params, collection_formats=None):

        formatted_query_params = ''

        # path parameters
        if path_params:
            path_params = self.sanitize_for_serialization(path_params)
            path_params = self.parameters_to_tuples(path_params, collection_formats)
            for k, v in path_params:
                # specified safe chars, encode everything
                resource_path = resource_path.replace(
                    '{%s}' % k,
                    quote(str(v), safe=self.configuration.safe_chars_for_path_param)
                )

        # query parameters
        if query_params:
            query_params = self.sanitize_for_serialization(query_params)
            query_params = self.parameters_to_tuples(query_params,
                                                     collection_formats)
            formatted_query_params = '?' + urlencode(query_params)

        # request url
        if _host is None:
            return self.configuration.host + resource_path + formatted_query_params
        else:
            # use server/host defined in path or operation instead
            return _host + resource_path + formatted_query_params

    def _get_host(self, request):
        hostname = request.host
        scheme = "https" if request.is_secure else "http"

        # Service mesh
        if hostname == "localhost":
            hostname = self.SERVICE_NAME
            scheme = 'http'
        return urlunsplit((scheme, hostname, '', '', ''))


def create_api_client(api_cls, configurations=None, client_settings=None):
    """
        Create client with configuration

        :param api_cls: Api Class to instance
        :param configurations: Dict of desired configuration see ConfigurationBuilder and Configuration class
        :param client_settings: Dict of desired api client settings see ApiClient class

        :return: Configured api client
    """
    if configurations:
        conf = ConfigurationBuilder(**configurations).build_configuration_from_upstream()
    else:
        conf = ConfigurationBuilder().build_configuration_from_upstream()

    custom_client_settings = {}
    if client_settings:
        custom_client_settings=client_settings

    return api_cls(CustomApiClient(configuration=conf, **custom_client_settings))