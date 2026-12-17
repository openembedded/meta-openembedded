SUMMARY = "A streaming multipart parser for Python"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=3b83ef96387f14655fc854ddc3c6bd57"

SRC_URI[sha256sum] = "3468d7e9f2d72ccd7d649b99318df3253de0b4c67f2a6db83fd5f40a01d63dcd"

inherit pypi python_hatchling ptest-python-pytest

DEPENDS += " \
    python3-dunamai-native \
    python3-jinja2-native \
    python3-tomlkit-native \
    python3-uv-dynamic-versioning-native \
"

# The sdist has no VCS metadata; pin the version instead of the 0.0.0 fallback
export UV_DYNAMIC_VERSIONING_BYPASS = "${PV}"

CVE_PRODUCT = "python-multipart"

RDEPENDS:${PN}-ptest += " \
	python3-pyyaml \
"
