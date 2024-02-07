SUMMARY = "Testsuite init script"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit systemd

SRC_URI = "file://testsuite.service \
	   file://testsuite.sh \
	   file://utils/helpers.sh \
	   file://tests/0000-smoke.sh \
	   file://tests/0001-bootrr.sh \
	   file://tests/0002-mybw.sh \
	   "

S = "${WORKDIR}"

SYSTEMD_PACKAGES = "${PN}"
SYSTEMD_SERVICE:${PN} = "testsuite.service"

do_compile () {
}

do_install () {
	install -d ${D}${systemd_system_unitdir}
	install -m 0644 ${WORKDIR}/testsuite.service ${D}${systemd_system_unitdir}

	install -d ${D}${bindir}
	install -m 0755 ${WORKDIR}/testsuite.sh ${D}${bindir}/

	install -d ${D}/usr/lib/testsuite/
	install -d ${D}/usr/lib/testsuite/utils
	install -d ${D}/usr/lib/testsuite/tests
	install -m 0755 ${WORKDIR}/utils/helpers.sh ${D}/usr/lib/testsuite/utils/

	install -m 0755 ${WORKDIR}/tests/0000-smoke.sh ${D}/usr/lib/testsuite/tests/
	install -m 0755 ${WORKDIR}/tests/0001-bootrr.sh ${D}/usr/lib/testsuite/tests/
	install -m 0755 ${WORKDIR}/tests/0002-mybw.sh ${D}/usr/lib/testsuite/tests/
}

