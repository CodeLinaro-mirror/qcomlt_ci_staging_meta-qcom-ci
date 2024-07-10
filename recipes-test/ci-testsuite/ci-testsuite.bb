SUMMARY = "QComLT CI Testsuite"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${WORKDIR}/git/LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57"

inherit systemd

SRC_URI = "git://git.codelinaro.org/linaro/qcomlt/ci/staging/ci-testsuite.git;protocol=https;branch=kselftest"
SRCREV = "9b97c71aba7c137f13cfd3fc39b1147f7240302e"

S = "${WORKDIR}/git"

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "ci-testsuite.service"

do_compile () {
}

do_install () {
	oe_runmake install SYSTEMD_PREFIX=${D}${systemd_system_unitdir} PREFIX=${D}${exec_prefix}
}

do_configure () {
}

# Kselftest runtime dependencies
RDEPENDS:${PN} += "bash iproute2 python3-core perl perl-module-io-handle"
FILES:${PN} += "/usr/lib/systemd/system-shutdown"
