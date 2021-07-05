import os
import subprocess
from shutil import rmtree, copy
from setuptools import setup
from setuptools.command.sdist import sdist


class CustomSdist(sdist):
    """Customized sdist to rename resource package from target to python_rest_server_codegen.jar"""

    def run(self):
        if os.path.exists("python_rest_server_codegen"):
            rmtree("python_rest_server_codegen")
        subprocess.check_call(["mvn", "clean", "package"])
        os.mkdir("python_rest_server_codegen")
        os.mkdir("python_rest_server_codegen/jar")
        copy("target/python-rest-server-codegen-0.jar", "python_rest_server_codegen/jar/python-rest-server-codegen.jar")
        with open('python_rest_server_codegen/__init__.py', 'w'): pass
        with open('python_rest_server_codegen/jar/__init__.py', 'w'): pass
        sdist.run(self)
        if os.path.exists("python_rest_server_codegen"):
            rmtree("python_rest_server_codegen")


# Branch naming is like bugfix/LDS-1234-bug-title
def format_branch_name(branch_name):
    return branch_name.replace("/", "_").replace("-", "_")

setup(
    name='python_rest_server_codegen',
    version_config={
        "dirty_template": "{branch}.dev{ccount}",
        "dev_template": "{branch}.dev{ccount}",
        "branch_formatter": format_branch_name,
    },
    setup_requires=['setuptools-git-versioning'],
    packages=['python_rest_server_codegen.jar'],
    package_data={'python_rest_server_codegen.jar': ['*.jar']},
    license='Apache-2.0',
    description='Python rest server codegen for Le Comptoir Des Pharmacies',
    long_description='Python rest server codegen for Le Comptoir Des Pharmacies',
    author='Le Comptoir Des Pharmacies',
    author_email='g.thrasibule@lecomptoirdespharmacies.fr',
    url='https://bitbucket.org/lecomptoirdespharmacies/python-rest-server-codegen',
    keywords=['openapi', 'python-rest-server-codegen', 'openapi3'],
    cmdclass={'sdist': CustomSdist},
)