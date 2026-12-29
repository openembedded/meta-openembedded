DESCRIPTION = "Colored terminal output for Python's logging module"
HOMEPAGE = "https://coloredlogs.readthedocs.io"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=764e737b117a38d773609885e8d04f0b"

SRC_URI[sha256sum] = "c84a74f0db021a6af3a22bd99f545b1123cd9a8c35f04935c2eae2c7d5d4f4f8"

inherit pypi setuptools3

do_install:append() {
    rm -rf ${D}${datadir}
}

RDEPENDS:${PN} += "\
    python3-humanfriendly \
"

BBCLASSEXTEND = "native nativesdk"
