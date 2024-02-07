#!/bin/sh

source /usr/lib/testsuite/utils/helpers.sh

TEST_BIN=mybin

command -v $TEST_BIN > /dev/null 2>&1

if [ $? -gt 0 ]; then
	testuite_report_test_skipped $1
	exit 0
fi

set -e

# mybin test

$TEST_BIN

set +e

testuite_report_test_pass $1

exit 0
