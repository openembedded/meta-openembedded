# Default build: no size optimizations, linked dynamically against the active
# TCLIBC.

require rsinit.inc

inherit cargo-update-recipe-crates ptest-cargo
