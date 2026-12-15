SUMMARY = "OpenTelemetry Python API"
DESCRIPTION = "Python API for OpenTelemetry, an open source \
observability framework for cloud native software."
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

SRC_URI[sha256sum] = "070965952c8c5c5fe4784b19c1a413aaa9d4f9e0651bc3cbac4aa8a74888acd9"

inherit pypi python_hatchling

RDEPENDS:${PN} += "python3-typing-extensions"
