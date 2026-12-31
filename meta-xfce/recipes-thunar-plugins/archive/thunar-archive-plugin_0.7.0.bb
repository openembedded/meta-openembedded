DESCRIPTION = "Thunar Archive Plugin allows you to create and extract archive files using file context menus in Thunar"
HOMEPAGE = "https://docs.xfce.org/xfce/thunar/archive"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=4cf66a4984120007c9881cc871cf49db"

XFCEBASEBUILDCLASS = "meson"
inherit thunar-plugin

SRC_URI[sha256sum] = "678f3ab4f93b550ac780497a012065b6e430f7f6906f50141fe6e6bd08dfbda2"

# install tap files in ${libdir}/thunar-archive-plugin
EXTRA_OEMESON += "--libexecdir=${libdir}"
