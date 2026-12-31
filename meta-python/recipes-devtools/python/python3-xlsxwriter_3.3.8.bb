SUMMARY = "Python 2 and 3 compatibility library"
HOMEPAGE = "https://xlsxwriter.readthedocs.io"
SECTION = "devel/python"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=c26d682aaa49c43836f47a4f6f3bef93"

inherit pypi python_setuptools_build_meta


RDEPENDS:${PN} += " \
	python3-crypt \
	python3-datetime \
	python3-compression \
	python3-numbers \
	python3-io \
"

SRC_URI[sha256sum] = "a34a7924a26d8c302d3a05f6324e18c76ff65f7b47efd7d0af585b786b79c007"

BBCLASSEXTEND = "native nativesdk"
