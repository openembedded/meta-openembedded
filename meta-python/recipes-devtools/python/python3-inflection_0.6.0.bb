SUMMARY = "A port of Ruby on Rails' inflection to Python."
HOMEPAGE = "https://pypi.org/project/inflection"
LICENSE = "MIT"
SECTION = "devel/python"
LIC_FILES_CHKSUM = "file://LICENSE;md5=2fb6fa1a6f1792d78de19ad1bb653c31"

SRC_URI[sha256sum] = "20ce4044e39b0d12a53ad63a1056a8e1faa9813b50c33a4109949e4510093559"

inherit pypi python_setuptools_build_meta ptest-python-pytest

do_install_ptest:append () {
	cp -f ${S}/test_inflection.py ${D}${PTEST_PATH}/
}


RDEPENDS:${PN} += "python3-pytest"

BBCLASSEXTEND = "native nativesdk"
