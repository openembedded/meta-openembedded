SUMMARY = "Speech recognition with OpenAI's Whisper model in C/C++"
DESCRIPTION = "whisper.cpp runs OpenAI's Whisper speech-to-text model on \
the ggml tensor library, with no Python at runtime."
HOMEPAGE = "https://github.com/ggml-org/whisper.cpp"
SECTION = "multimedia"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=223b26b3c1143120c87e2b13111d3e99"

DEPENDS = "ggml"

SRCREV = "96ec4d9823e9d0211944172da35f9f29134af990"
SRC_URI = "git://github.com/ggml-org/whisper.cpp.git;protocol=https;branch=master;tag=v${PV} \
           file://0001-cmake-add-option-to-disable-building-talk-llama.patch \
           "

inherit cmake

EXTRA_OECMAKE = " \
    -DBUILD_SHARED_LIBS=ON \
    -DWHISPER_USE_SYSTEM_GGML=ON \
    -DWHISPER_BUILD_IS_DEV=OFF \
    -DWHISPER_BUILD_TESTS=OFF \
"

PACKAGECONFIG[ffmpeg] = "-DWHISPER_COMMON_FFMPEG=ON,-DWHISPER_COMMON_FFMPEG=OFF,ffmpeg"
PACKAGECONFIG[sdl2] = "-DWHISPER_SDL2=ON -DWHISPER_BUILD_TALK_LLAMA=OFF,-DWHISPER_SDL2=OFF,virtual/libsdl2"

PACKAGES =+ "${PN}-cli ${PN}-server ${PN}-tools ${PN}-parakeet ${PN}-stream"

RRECOMMENDS:${PN}-cli = "whisper-models"
RRECOMMENDS:${PN}-stream = "whisper-models"

FILES:${PN}-cli = "${bindir}/whisper-cli ${bindir}/whisper-vad-speech-segments"
FILES:${PN}-server = "${bindir}/whisper-server"
FILES:${PN}-tools = "${bindir}/whisper-bench ${bindir}/whisper-quantize"
FILES:${PN}-parakeet = "${bindir}/parakeet-* ${libdir}/libparakeet${SOLIBS}"
FILES:${PN}-stream = "${bindir}/whisper-stream ${bindir}/whisper-command ${bindir}/whisper-lsp"

DEBIAN_NOAUTONAME:${PN}-cli = "1"
DEBIAN_NOAUTONAME:${PN}-server = "1"
DEBIAN_NOAUTONAME:${PN}-tools = "1"
DEBIAN_NOAUTONAME:${PN}-parakeet = "1"
DEBIAN_NOAUTONAME:${PN}-stream = "1"
