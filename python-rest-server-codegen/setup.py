import subprocess
import re
import glob
import shutil
from setuptools import setup
from setuptools.command.build_py import build_py


class CustomBuild(build_py):
  def run(self):
    subprocess.check_call(["mvn", "clean", "package", "-DskipTests"])
    for file in glob.glob("target/*.jar"):
      shutil.copy(file, "jar")
    build_py.run(self)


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
  name='python_rest_server_codegen',
  version_config={
    "dirty_template": "{tag}.{branch}{ccount}",
    "dev_template": "{tag}.{branch}{ccount}",
    "branch_formatter": format_branch_name,
  },
  setup_requires=['setuptools-git-versioning'],
  packages=['python_rest_server_codegen'],
  package_data={
    # If any package contains *.txt or *.rst files, include them:
    'python_rest_server_codegen': ['*.jar'],
  },
  # As we use 'target' which is non existent until build, we can not provide source distribution
  package_dir={'python_rest_server_codegen': 'jar'},
  license='Apache-2.0',
  description='Python rest server codegen for Le Comptoir Des Pharmacies',
  long_description='Python rest server codegen for Le Comptoir Des Pharmacies',
  author='Le Comptoir Des Pharmacies',
  author_email='g.thrasibule@lecomptoirdespharmacies.fr',
  url='https://bitbucket.org/lecomptoirdespharmacies/lcdp-openapi-codegen',
  keywords=['openapi', 'python-rest-server-codegen', 'openapi3'],
  cmdclass={'build_py': CustomBuild},
)
