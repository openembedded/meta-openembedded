SUMMARY = "Command line utility to communicate with ModBus slave (RTU or TCP)"
DESCRIPTION = "mbpoll can: read discrete inputs; read and write binary outputs \
(coil); read input registers; read and write output registers (holding register). \
The reading and writing registers may be in decimal, hexadecimal or floating single \
precision."
LICENSE = "GPL-3.0-only"
HOMEPAGE = "https://github.com/epsilonrt/mbpoll"
LIC_FILES_CHKSUM = "file://COPYING;md5=1ebbd3e34237af26da5dc08a4e440464"
DEPENDS = "libmodbus (>=3.1.4)"

SRC_URI = "git://github.com/epsilonrt/mbpoll;protocol=https;branch=master;tag=v${PV}"
SRCREV = "3e02539dc215fab9ead7067626659292c1a021ff"

UPSTREAM_CHECK_GITTAGREGEX = "^v(?P<pver>\d+(\.\d+)+)$"

inherit pkgconfig cmake bash-completion

PACKAGES += "${PN}-zsh-completion"
FILES:${PN}-zsh-completion = "${datadir}/zsh/site-functions"
