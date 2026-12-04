SUMMARY = "efficient arrays of booleans -- C extension"
DESCRIPTION = "A high-level Python efficient arrays of booleans -- C extension"
HOMEPAGE = "https://github.com/ilanschnell/bitarray"
LICENSE = "PSF-2.0"
LIC_FILES_CHKSUM = "file://PKG-INFO;beginline=8;endline=8;md5=6abe80c028e4ee53045a33ae807c64fd"

SRC_URI[sha256sum] = "b0383158d7cbbf5268b5a1eec299c86333e8b0bb0e71cc9be808a75702942f61"

inherit python_setuptools_build_meta pypi

BBCLASSEXTEND = "native nativesdk"
