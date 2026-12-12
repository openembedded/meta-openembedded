SUMMARY = "a lightweight template library"
HOMEPAGE = "https://github.com/akornatskyy/wheezy.template"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=fa10554c46b94944529c6a886cf85631"

SRC_URI[sha256sum] = "8e286a5e708ae2dea75d17796885a036cfb5860b7202d111f18855919ced3c11"

inherit pypi python_setuptools_build_meta

DEPENDS += "python3-wheel-native"

BBCLASSEXTEND = "native"
