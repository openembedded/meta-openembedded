SUMMARY = "OpenTelemetry Python SDK"
DESCRIPTION = "Python SDK for OpenTelemetry, an open source \
observability framework for cloud native software."
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=86d3f3a95c324c9479bd8986968f4327"

SRC_URI[sha256sum] = "11de3f580ca275c8b7e57429c74edb5cea129f5d23222055380be67a683940ce"

inherit pypi python_hatchling

RDEPENDS:${PN} += " \
    python3-opentelemetry-api \
    python3-opentelemetry-semantic-conventions \
    python3-typing-extensions \
"
