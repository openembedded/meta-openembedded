SUMMARY = "Speech recognition with OpenAI's Whisper model in C/C++"
DESCRIPTION = "whisper.cpp runs OpenAI's Whisper speech-to-text model on \
the ggml tensor library, with no Python at runtime."
HOMEPAGE = "https://github.com/ggml-org/whisper.cpp"
SECTION = "multimedia"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=223b26b3c1143120c87e2b13111d3e99"

DEPENDS = "ggml"

SRCREV = "96ec4d9823e9d0211944172da35f9f29134af990"
SRC_URI = "git://github.com/ggml-org/whisper.cpp.git;protocol=https;branch=master;tag=v${PV}"

inherit cmake

EXTRA_OECMAKE = " \
    -DBUILD_SHARED_LIBS=ON \
    -DWHISPER_USE_SYSTEM_GGML=ON \
    -DWHISPER_BUILD_IS_DEV=OFF \
    -DWHISPER_BUILD_TESTS=OFF \
"

PACKAGES =+ "${PN}-cli ${PN}-server ${PN}-tools ${PN}-parakeet"

RRECOMMENDS:${PN}-cli = "whisper-models"

FILES:${PN}-cli = "${bindir}/whisper-cli ${bindir}/whisper-vad-speech-segments"
FILES:${PN}-server = "${bindir}/whisper-server"
FILES:${PN}-tools = "${bindir}/whisper-bench ${bindir}/whisper-quantize"
FILES:${PN}-parakeet = "${bindir}/parakeet-* ${libdir}/libparakeet${SOLIBS}"

DEBIAN_NOAUTONAME:${PN}-cli = "1"
DEBIAN_NOAUTONAME:${PN}-server = "1"
DEBIAN_NOAUTONAME:${PN}-tools = "1"
DEBIAN_NOAUTONAME:${PN}-parakeet = "1"
