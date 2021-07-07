from connexion.apis import flask_utils

import api.server.gen.utils.token as token_manager
from connexion.resolver import RestyResolver, Resolver
import re


class ApiResolver(RestyResolver):
    """
    Customized resolver for python convention written endpoints
    """

    def __init__(self, default_module_name, collection_endpoint_name='search'):
        """
        :param default_module_name: Default module name for operations
        :type default_module_name: str
        """
        RestyResolver.__init__(self, default_module_name, collection_endpoint_name)

    def resolve_operation_id(self, operation):
        """
        Resolves the operationId using REST semantics unless explicitly configured in the spec

        :type operation: connexion.operations.AbstractOperation
        """
        if operation.operation_id:

            camel_case_operation_id = "{}".format(Resolver.resolve_operation_id(self, operation))
            python_operation_id = re.sub(r'(?<!^)(?=[A-Z])', '_', camel_case_operation_id).lower()
            flask_endpoint = operation.api.blueprint.url_prefix + '.' + flask_utils.flaskify_endpoint(
                python_operation_id)
            token_manager.flask_endpoint_to_restrict[flask_endpoint] = operation._operation.get("x-restrict")
            return python_operation_id

        return RestyResolver.resolve_operation_id_using_rest_semantics(operation)
