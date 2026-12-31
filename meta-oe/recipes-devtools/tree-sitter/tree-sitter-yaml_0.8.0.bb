require tree-sitter-grammar.inc

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=92d9c25147972986a42a9bdc1886746c"

SRC_URI = "git://github.com/tree-sitter-grammars/tree-sitter-yaml.git;protocol=https;branch=master;tag=v${PV}"
SRCREV = "53883504a69172b4d9e94684ebeacf0b53dc1d83"
UPSTREAM_CHECK_GITTAGREGEX = "^v(?P<pver>\d+(\.\d+)+)$"
