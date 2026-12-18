# Size optimized build against the active TCLIBC. Linked statically if TCLIBC
# is musl, else dynamically due to missing toolchain support.
#
# The ptests are built with the size optimized settings as well.

require rsinit.inc
require rsinit-sizeopt.inc

inherit ptest-cargo
