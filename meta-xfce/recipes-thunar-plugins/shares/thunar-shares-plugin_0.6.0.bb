SUMMARY = "Quickly share a folder using Samba from Thunar"
HOMEPAGE = "https://docs.xfce.org/xfce/thunar/thunar-shares-plugin"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=59530bdf33659b29e73d4adb9f9f6552"

XFCEBASEBUILDCLASS = "meson"
inherit thunar-plugin features_check

ANY_OF_DISTRO_FEATURES = "${GTK3DISTROFEATURES}"
REQUIRED_DISTRO_FEATURES = "pam"

SRC_URI[sha256sum] = "c89c33605e0819ccd1bd9c3fcfb201f96cbb809aa2ab384dc52bb1b53e139117"

RDEPENDS:${PN} += "samba-server"
