SUMMARY = "Converting Can (Controller Area Network) Database Formats"
HOMEPAGE = "https://github.com/ebroecker/canmatrix"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=bb3bdbe015537f08812c87d93670ea1b"

SRC_URI[sha256sum] = "8bef3b900a27d05042be7580362f019fe2ae99c6af899cd398da348932f6f154"

inherit pypi python_setuptools_build_meta

RDEPENDS:${PN} += "\
  python3-attrs \
  python3-click \
"
