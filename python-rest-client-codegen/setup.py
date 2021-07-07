import os
import fnmatch
import subprocess
from shutil import rmtree, copy
from setuptools import setup
from setuptools.command.sdist import sdist


def findFileWithPattern(pattern, path):
    result = []
    for root, dirs, files in os.walk(path):
        for name in files:
            if fnmatch.fnmatch(name, pattern):
                result.append(os.path.join(root, name))
    return result


def findJar():
    jars = findFileWithPattern("*.jar", "target")
    for jar in jars:
        if not jar.endswith("tests.jar"):
            return jar


class CustomSdist(sdist):
    """Customized sdist to rename resource package from target to python_rest_client_codegen.jar"""

    def run(self):
        if os.path.exists("python_rest_client_codegen"):
            rmtree("python_rest_client_codegen")
        subprocess.check_call(["mvn", "clean", "package"], shell=True)
        os.mkdir("python_rest_client_codegen")
        os.mkdir("python_rest_client_codegen/jar")
        copy(findJar(), "python_rest_client_codegen/jar/python-rest-client-codegen.jar")
        with open('python_rest_client_codegen/__init__.py', 'w'): pass
        with open('python_rest_client_codegen/jar/__init__.py', 'w'): pass
        sdist.run(self)
        if os.path.exists("python_rest_client_codegen"):
            rmtree("python_rest_client_codegen")


# Branch naming is like bugfix/LDS-1234-bug-title
def format_branch_name(branch_name):
    return branch_name.replace("/", "_").replace("-", "_")


setup(
    name='python_rest_client_codegen',
    version_config={
        "dev_template": "{branch}.dev{ccount}",
        "branch_formatter": format_branch_name,
    },
    setup_requires=['lcdp-setuptools-git-versioning>=1.3.7'],
    packages=['python_rest_client_codegen.jar'],
    package_data={'python_rest_client_codegen.jar': ['*.jar']},
    license='Apache-2.0',
    description='Python rest client codegen for Le Comptoir Des Pharmacies',
    long_description='Python rest client codegen for Le Comptoir Des Pharmacies',
    author='Le Comptoir Des Pharmacies',
    author_email='g.thrasibule@lecomptoirdespharmacies.fr',
    url='https://bitbucket.org/lecomptoirdespharmacies/lcdp-api',
    keywords=['openapi', 'rest-api', 'rest', 'openapi3'],
    cmdclass={'sdist': CustomSdist},
)
