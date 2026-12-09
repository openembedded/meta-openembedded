SUMMARY = "Hypothetical indexes for PostgreSQL"
DESCRIPTION = "HypoPG adds hypothetical indexes to PostgreSQL. A \
hypothetical index costs no CPU or disk to create, and EXPLAIN shows \
whether the planner would use it for a query."
HOMEPAGE = "https://github.com/HypoPG/hypopg"
BUGTRACKER = "https://github.com/HypoPG/hypopg/issues"
LICENSE = "PostgreSQL"
LIC_FILES_CHKSUM = "file://LICENSE;md5=fd5e330374c6705d84fcf650c9daaa1b"

SRC_URI = "git://github.com/HypoPG/hypopg.git;protocol=https;branch=REL1_STABLE;tag=${PV}"
SRCREV = "9ab5c4fd3701b14ca3c996da360bba9fa5e9b970"

inherit ptest-pgxs
