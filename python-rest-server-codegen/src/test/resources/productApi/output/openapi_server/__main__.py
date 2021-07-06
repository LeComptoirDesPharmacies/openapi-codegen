#!/usr/bin/env python3

import connexion

from api.server.gen.utils.api_resolver import ApiResolver
from api.server.gen.openapi_server import encoder


def main():
    app = connexion.App(__name__, specification_dir='./openapi/')
    app.app.json_encoder = encoder.JSONEncoder
    app.add_api('openapi.yaml',
                resolver=ApiResolver('openapi_server.controllers'),
                arguments={'title': 'lcdp-monolith-service'},
                pythonic_params=True)

    app.run(port=8080)


if __name__ == '__main__':
    main()
