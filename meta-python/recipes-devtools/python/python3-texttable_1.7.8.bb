SUMMARY = "module for creating simple ASCII tables"
HOMEPAGE = "https://github.com/foutaise/texttable/"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7a97cdac2d9679ffdcfef3dc036d24f6"

inherit pypi setuptools3

SRC_URI[sha256sum] = "bfd1c41b70b793c994ac987a7b2a89628f7b3f8f1bfae5f125d8303d0e73521d"

BBCLASSEXTEND = "native nativesdk"
