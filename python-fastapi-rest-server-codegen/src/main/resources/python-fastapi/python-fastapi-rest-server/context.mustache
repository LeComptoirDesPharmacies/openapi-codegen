def create_context(request, token_bearerAuth=None, **kwargs):
    security_context = None
    if token_bearerAuth:
        str_id = token_bearerAuth.get('id', None)
        security_context = SecurityContext(
            int(str_id) if str_id else str_id,
            token_bearerAuth.get('role', None),
            token_bearerAuth.get('capabilities', None)
        )

    # Return context according token
    return Context(security_context, request)

class Context:
    def __init__(self, security_context, request):
        self.security_context = security_context
        self.request = request

    def get_http_request(self):
        return self.request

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