SUMMARY = "Typing stubs for psutil"
HOMEPAGE = "https://github.com/python/typeshed"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ec038232ab86edd7354b091c54e190e2"

inherit pypi python_setuptools_build_meta

SRC_URI[sha256sum] = "a65f97235ac33751c85cee0c5679f6aa4e70fb874b2913f6ded27e44a8b0c6b7"

BBCLASSEXTEND = "native"

RDEPENDS:${PN} += "\
	python3-psutil \
"
