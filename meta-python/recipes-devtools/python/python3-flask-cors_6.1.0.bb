HOMEPAGE = "https://pypi.python.org/pypi/Flask-Cors/"
SUMMARY = "A Flask extension adding a decorator for CORS support"
DESCRIPTION = "\
  A Flask extension for handling Cross Origin Resource Sharing (CORS), making cross-origin AJAX possible \
  "
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://PKG-INFO;beginline=6;endline=6;md5=134f1026f0de92fd30e71976590a2868"

CVE_PRODUCT = "flask-cors"

inherit pypi python_setuptools_build_meta

DEPENDS += "python3-setuptools-scm-native"
SRC_URI[sha256sum] = "ee82b4c1578274ab82f63c26dbf0235165514128f8a61bd4da79ecf79c618e06"

RDEPENDS:${PN} += "python3-flask"
