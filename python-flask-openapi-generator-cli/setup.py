import re
from setuptools import setup

TOP_LEVEL_PACKAGE_NAME = "python_flask_openapi_generator_cli"

setup(
  name='python-flask-openapi-generator-cli',
  version_config={
    "dirty_template": "{tag}.post{ccount}+git.{sha}", # See : https://github.com/dolfinus/setuptools-git-versioning/pull/16#issuecomment-867444549
  },
  install_requires=[
    "importlib-resources==5.2.1; python_version < '3.9'",
    "python-openapi-generator-cli-jar==5.3rc1",
    "python-flask-rest-server-codegen",
    "python-flask-rest-client-codegen",
    "lcdp-api",
  ],
  setup_requires=['setuptools-git-versioning==1.4.0'],
  packages=[TOP_LEVEL_PACKAGE_NAME],
  package_data={TOP_LEVEL_PACKAGE_NAME: ["*.jar"]},
  package_dir={TOP_LEVEL_PACKAGE_NAME: 'codegen'},
  license='Apache-2.0',
  description='Python rest client codegen for Le Comptoir Des Pharmacies',
  long_description='Python rest client codegen for Le Comptoir Des Pharmacies',
  author='Le Comptoir Des Pharmacies',
  author_email='g.thrasibule@lecomptoirdespharmacies.fr',
  url='https://bitbucket.org/lecomptoirdespharmacies/lcdp-openapi-codegen',
  keywords=['openapi', 'rest-api', 'rest', 'openapi3'],
)
