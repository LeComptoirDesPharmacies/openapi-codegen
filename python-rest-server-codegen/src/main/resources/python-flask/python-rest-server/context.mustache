import connexion

def create_context():
    # Get decoded token from request
    token_info = connexion.context['token_info']

    security_context = None
    if token_info:
        security_context = SecurityContext(
            token_info.get('decoded_token').get('id', None),
            token_info.get('decoded_token').get('role', None),
            token_info.get('decoded_token').get('capabilities', None),
            token_info.get('token', None)
        )

    # Return context according token
    return Context(security_context)

class Context:
    def __init__(self, security_context):
        self.security_context = security_context

    def get_security_context(self):
        return self.security_context

class SecurityContext:
    def __init__(self, id, role, capabilities, token):
        self.id = id
        self.role = role
        self.capabilities = capabilities
        self.token = token

    def get_id(self):
        return self.id

    def get_role(self):
        return self.role

    def get_capabilities(self):
        return self.capabilities

    def get_token(self):
        return self.token