SUMMARY = "Typing stubs for setuptools"
HOMEPAGE = "https://github.com/python/typeshed"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://PKG-INFO;beginline=6;endline=6;md5=320eb2c24b8d2e890b6800000ce9352c"

inherit pypi python_setuptools_build_meta


SRC_URI[sha256sum] = "c9845a6596eeb64b18e87e5c5d6dd18c3c826fa93784ed39f34822a8956d0356"

BBCLASSEXTEND = "native"
