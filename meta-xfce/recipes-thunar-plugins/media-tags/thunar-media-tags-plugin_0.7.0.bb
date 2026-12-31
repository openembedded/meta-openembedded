SUMMARY = "Adds ID3/OGG tag support to the Thunar bulk rename dialog"
HOMEPAGE = "https://docs.xfce.org/xfce/thunar/media-tags"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=b234ee4d69f5fce4486a80fdaf4a4263"

XFCEBASEBUILDCLASS = "meson"
inherit thunar-plugin

DEPENDS += "taglib"

SRC_URI[sha256sum] = "4af5bc7dd3900491c620588db1ca3b30eb250199aa2064b92bf0f6e581c0d6ef"
