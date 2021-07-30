import re
from setuptools import setup

TOP_LEVEL_PACKAGE_NAME = "python_openapi_generator_cli"

# Branch naming is like bugfix/LDS-1234-bug-title
def format_branch_name(name):
  return name

setup(
  name='python-openapi-generator-cli',
  version_config={
    "dirty_template": "{tag}.post{ccount}+git.{sha}", # See : https://github.com/dolfinus/setuptools-git-versioning/pull/16#issuecomment-867444549
    "branch_formatter": format_branch_name,
  },
  install_requires=[
    "python-openapi-generator-cli-jar==5.2.0",
    "python-rest-server-codegen",
    "python-rest-client-codegen",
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
