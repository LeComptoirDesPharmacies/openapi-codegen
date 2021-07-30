import connexion

def create_context():
    # Get decoded token from request
    token_info = connexion.context['token_info']

    security_context = None
    if token_info:
        security_context = SecurityContext(
            token_info.get('id', None),
            token_info.get('role', None),
            token_info.get('capabilities', None)
        )

    # Return context according token
    return Context(security_context, connexion.request.headers)

class Context:
    def __init__(self, security_context, headers):
        self.security_context = security_context
        self.headers = headers

    def get_http_request_header(self):
        return self.headers

    def get_security_context(self):
        return self.security_context

class SecurityContext:
    def __init__(self, id, role, capabilities):
        self.id = id
        self.role = role
        self.capabilities = capabilities

    def get_id(self):
        return self.id

    def get_role(self):
        return self.role

    def get_capabilities(self):
        return self.capabilities