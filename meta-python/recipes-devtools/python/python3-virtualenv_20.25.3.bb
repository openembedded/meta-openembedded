# SPDX-License-Identifier: MIT
# Copyright (C) 2023 iris-GmbH infrared & intelligent sensors

SUMMARY = "A tool for creating isolated virtual python environments."
HOMEPAGE = "https://github.com/pypa/virtualenv"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=0ce089158cf60a8ab6abb452b6405538"

SRC_URI += "file://CVE-2026-22702.patch \
            file://CVE-2024-53899.patch \
            file://CVE-2026-113776.patch \
            file://powershell-curly-quotes.patch \
            file://CVE-2026-113732.patch \
            file://fish3-multibyte-quoting.patch \
            file://bash-prompt-escaping-prerequisite.patch \
            file://CVE-2026-113726.patch \
            file://CVE-2026-113725.patch \
            file://CVE-2026-113715.patch \
            file://ensure-within-prerequisite.patch \
            file://CVE-2026-113716.patch \
            file://CVE-2026-113723.patch \
            file://bash-prompt-state-followup.patch \
            file://CVE-2026-113720.patch \
            file://CVE-2026-113719.patch \
            file://CVE-2026-113721.patch \
            file://CVE-2026-113722.patch \
            file://seed-record-exclusive-write.patch \
            file://CVE-2026-102938.patch \
            file://CVE-2026-113713.patch \
            file://seed-pypi-verified-https.patch \
            file://CVE-2026-102930.patch \
            file://seed-require-wheel-digests.patch \
            file://seed-verify-wheels-before-caching.patch \
            file://seed-isolate-pip-install.patch \
            file://seed-isolate-wheel-cache.patch \
"
SRC_URI[sha256sum] = "7bb554bbdfeaacc3349fa614ea5bff6ac300fc7c335e9facf3a3bcfc703f45be"

BBCLASSEXTEND = "native nativesdk"
inherit pypi python_hatchling

DEPENDS += "\
    python3-hatch-vcs-native \
"

RDEPENDS:${PN} += " \
    python3-distlib \
    python3-filelock \
    python3-packaging \
    python3-platformdirs \
"
