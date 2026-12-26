SUMMARY = "Simple library to convert RTF to text"
DESCRIPTION = "striprtf converts Rich Text Format (RTF) files to plain text."
HOMEPAGE = "https://github.com/joshy/striprtf"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7f34550ca55dff99b9d50c5b28f4c266"

# The PyPI sdist lacks the tests.
SRC_URI = "git://github.com/joshy/striprtf.git;protocol=https;branch=master;tag=v${PV}"
SRCREV = "6365066867a5d94dff6d2d534e01138d34550d45"

inherit python_hatchling ptest-python-pytest

DEPENDS += "python3-hatch-vcs-native"

RDEPENDS:${PN} += "python3-codecs"
