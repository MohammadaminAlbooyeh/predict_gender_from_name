from setuptools import setup, find_packages

setup(
    name="pfe-common",
    version="0.0.1",
    packages=find_packages(),
    install_requires=[
        "confluent-kafka>=2.3.0",
    ],
    python_requires=">=3.10",
)
