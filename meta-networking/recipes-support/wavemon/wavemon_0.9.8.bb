SUMMARY = "wavemon is a wireless device monitoring application"
HOMEPAGE = "https://github.com/uoaerg/wavemon"
DESCRIPTION = "wavemon is a wireless device monitoring application that \
	allows you to watch signal and noise levels, packet \
	statistics, device configuration and network parameters of \
	your wireless network hardware."

LICENSE = "GPL-3.0-or-later AND ISC"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464 \
                    file://LICENSE.iw;md5=878618a5c4af25e9b93ef0be1a93f774"

PACKAGECONFIG ??= "cap"
PACKAGECONFIG[cap] = "--with-libcap,--without-libcap,libcap"

DEPENDS = "libnl ncurses"

SRC_URI = "git://github.com/uoaerg/wavemon;nobranch=1;protocol=https;tag=v${PV}"
SRCREV = "b4850ab601f694ea12b875e55a576720e7e2f0c8"
UPSTREAM_CHECK_GITTAGREGEX = "^v(?P<pver>\d+(\.\d+)+)$"

# Needs some help to find libnl3 headers.
# Reorder -pthread flag on the command line.
EXTRA_OEMAKE = "\
    CC='${CC}' CFLAGS='${CFLAGS} -pthread -I${STAGING_INCDIR}/libnl3' \
"


# wavemon does not support using out-of-tree builds
inherit autotools-brokensep pkgconfig
