from openapi_client.configuration import Configuration
from openapi_client.configuration_builder import ConfigurationBuilder
from openapi_client.api_client import ApiClient
from openapi_client.api.auth_api import AuthApi


api_conf_builder = ConfigurationBuilder()
api_conf = api_conf_builder.build_configuration_from_upstream()
client = ApiClient(api_conf)

auth_api = AuthApi(client)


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