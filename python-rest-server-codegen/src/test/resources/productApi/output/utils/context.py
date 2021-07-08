from api.server.utils.token import get_token_from_request

class Context:

    def __init__(self, client_id, role, capabilities):
        self.client_id = client_id
        self.role = role
        self.capabilities = capabilities

    def get_client_id(self):
        return self.client_id

    def get_role(self):
        return self.role

    def get_capabilities(self):
        return self.capabilities

    def create_context_from_request(request_token):
        # Get decoded token from request
        decoded_token = get_token_from_request(request_token)
        # Return context according token
        return Context(decoded_token['id'], decoded_token['role'], decoded_token['capabilities'])