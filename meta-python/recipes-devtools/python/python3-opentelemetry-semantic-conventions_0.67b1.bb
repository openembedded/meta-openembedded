SUMMARY = "OpenTelemetry Semantic Conventions"
DESCRIPTION = "Semantic conventions for OpenTelemetry, an open source \
observability framework for cloud native software."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

SRC_URI[sha256sum] = "5df8882bf844fb44d1a8e9be1ac71264fbb8a810e3a88bc677677f486c8e6208"

inherit pypi python_hatchling

UPSTREAM_CHECK_REGEX = "(?i)opentelemetry[_-]semantic[_-]conventions-(?P<pver>\d+(\.\d+)+b\d+)\.tar\.gz"

RDEPENDS:${PN} += " \
    python3-opentelemetry-api \
    python3-typing-extensions \
"
