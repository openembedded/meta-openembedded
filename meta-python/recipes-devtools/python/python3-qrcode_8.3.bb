SUMMARY = "QR Code image generator"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=4b802d2a65df4626623c79757f486af9"

SRC_URI[sha256sum] = "9af5188109df722bd6b629bc66753d863f4c14023f4bf6086720b4e0d0a15155"

inherit pypi python_poetry_core

PACKAGECONFIG ?= "pillow png"
PACKAGECONFIG[pillow] = ",,,python3-pillow"
PACKAGECONFIG[png] = ",,,python3-pypng"

RDEPENDS:${PN} = " \
    python3-typing-extensions \
"
