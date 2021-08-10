from api.consume.gen.auth.configuration import Configuration
from api.consume.gen.auth.configuration_builder import ConfigurationBuilder
from api.consume.gen.auth.api_client import ApiClient
from six.moves.urllib.parse import urlencode
from six.moves.urllib.parse import quote
from api.consume.gen.auth.controllers.auth_api import AuthApi



class CustomApiClient(ApiClient):
    
    AUTHAPI_LOGIN_URI = {'uri': '/token', 'method': 'POST'}

    def __init__(self, configuration=None, header_name=None, header_value=None, cookie=None, pool_threads=1):
        super().__init__(configuration, header_name, header_value, cookie, pool_threads)

    def forward_auth(self, headers):
        return None

    def create_auth_settings(self, scheme, value):
        return None

    def generate_url(self, _host, resource_path, path_params, query_params, collection_formats=None):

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

api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
auth_api = AuthApi(CustomApiClient(api_conf))
