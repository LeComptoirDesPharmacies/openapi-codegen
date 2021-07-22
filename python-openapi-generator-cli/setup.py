import re
from setuptools import setup

TOP_LEVEL_PACKAGE_NAME = "python_openapi_generator_cli"

# Branch naming is like bugfix/LDS-1234-bug-title
def format_branch_name(name):
  # If branch has name like "bugfix/issue-1234-bug-title", take only "1234" part
  pattern = re.compile('^(bugfix|feature|hotfix|proposal|release)\/LDS-([0-9]+)-\S+')

  match = pattern.search(name)
  if match:
    return match.group(2)

  # function is called even if branch name is not used in a current template
  # just left properly named branches intact
  if name == "master":
    return name

  # fail in case of wrong branch names like "bugfix/issue-title"
  raise ValueError(f"Wrong branch name: {name}")


setup(
  name='python-openapi-generator-cli',
  version_config={
    "dirty_template": "{tag}.{branch}{ccount}",
    "dev_template": "{tag}.{branch}{ccount}",
    "branch_formatter": format_branch_name,
  },
  install_requires=[
    "python-openapi-generator-cli-jar==5.2.0",
    "python-rest-server-codegen",
    "python-rest-client-codegen",
    "lcdp-api",
  ],
  setup_requires=['lcdp-setuptools-git-versioning>=1.3.7'],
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
