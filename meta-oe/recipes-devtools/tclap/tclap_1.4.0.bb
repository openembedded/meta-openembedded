SUMMARY = "Templatized C++ Command Line Parser"
HOMEPAGE = "http://tclap.sourceforge.net/"
DESCRIPTION = "TCLAP is a small, flexible library that provides a simple interface \
for defining and accessing command line arguments. It was intially inspired by the \
user friendly CLAP libary. The difference is that this library is templatized, so \
the argument class is type independent. Type independence avoids identical-except-for-type \
objects, such as IntArg, FloatArg, and StringArg. While the library is not strictly \
compliant with the GNU or POSIX standards, it is close. \
"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://COPYING;md5=79e4a7d0162e3a5de4c399b35829ca01"

SRC_URI = "${SOURCEFORGE_MIRROR}/tclap/v${PV}/tclap-${PV}.tar.gz"
SRC_URI[sha256sum] = "413014a7e68740d9aa972a058532e3e9959b4af7509d6ae7b11a8c1828378567"

# Releases are published as tarballs only; the git repository has no tags for them
UPSTREAM_CHECK_URI = "https://sourceforge.net/projects/tclap/files/"
UPSTREAM_CHECK_REGEX = "/files/v(?P<pver>\d+(\.\d+)+)/"

inherit cmake

ALLOW_EMPTY:${PN} = "1"

BBCLASSEXTEND = "native nativesdk"
