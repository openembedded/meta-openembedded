# Default build: no size optimizations, linked dynamically against the active
# TCLIBC. See rsinit-small for size optimized variant.

require rsinit.inc

inherit cargo-update-recipe-crates ptest-cargo
