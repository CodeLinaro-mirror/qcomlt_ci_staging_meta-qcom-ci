require recipes-test/images/initramfs-test-image.bb

PACKAGE_INSTALL += " \
	fastrpc \
	pd-mapper \
	qrtr \
	rmtfs \
	tqftpserv \
	sysbench \
	testsuite \
"
