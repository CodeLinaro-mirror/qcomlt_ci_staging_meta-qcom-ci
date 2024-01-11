SUMMARY = "Testsuite init script"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit systemd

SRC_URI = "file://testsuite.service \
	   file://testsuite.sh \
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
}

