SUMMARY = "Simple WebSocket server and client for Python"
HOMEPAGE = "https://code.miguelgrinberg.com/miguelgrinberg/simple-websocket"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=9d272c9fe2437531b5bbecf4fcc82e24"

inherit pypi python_setuptools_build_meta ptest-python-pytest

SRC_URI[sha256sum] = "e2a4651c66954c395fd58fb0058633d8f033e7ca535a59e15f7b9e2b0f6e9a79"

RDEPENDS:${PN} += " \
    python3-asyncio \
    python3-io \
    python3-wsproto \
"

RDEPENDS:${PN}-ptest += " \
    python3-pytest-asyncio \
"
