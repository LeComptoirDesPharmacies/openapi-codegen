from openapi_client.configuration import Configuration
from openapi_client.configuration_builder import ConfigurationBuilder
from openapi_client.api_client import ApiClient
from openapi_client.api.auth_api import AuthApi


api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
client = ApiClient(api_conf)

auth_api = AuthApi(client)


uris = { 
    AuthApi.login: {'uri': '/session', 'method': 'POST'}, 
    AuthApi.logout: {'uri': '/session/{sessionId}', 'method': 'DELETE'}
}

def forward_auth(headers):
    if 'x-recaptcha-token' in headers:
      return create_auth_settings('apiKeyAuth', headers.get('x-recaptcha-token'))
    
    
    if 'Authorization' in headers:
        bearer, _, token = headers.get('Authorization').partition(' ')
        return create_auth_settings('bearerAuth', token)
    
    return None

def create_auth_settings(scheme, value):
    if 'apiKeyAuth' == scheme:
      conf = Configuration()
      conf.api_key['x-recaptcha-token'] = value
      return conf.auth_settings()['apiKeyAuth']
    
    
    if 'bearerAuth' == scheme:
        conf = Configuration()
        conf.access_token = value
        return conf.auth_settings()['bearerAuth']
    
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
