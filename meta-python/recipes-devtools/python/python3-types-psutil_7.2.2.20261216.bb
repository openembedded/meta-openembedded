SUMMARY = "Typing stubs for psutil"
HOMEPAGE = "https://github.com/python/typeshed"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ec038232ab86edd7354b091c54e190e2"

inherit pypi python_setuptools_build_meta

SRC_URI[sha256sum] = "679bd9e62e67b43f5ebcdc1f37f1442f25d5456e94a0223f156e5e2646c8101a"

BBCLASSEXTEND = "native"

RDEPENDS:${PN} += "\
	python3-psutil \
"
