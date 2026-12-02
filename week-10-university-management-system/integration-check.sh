#!/usr/bin/env sh
set -eu
SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
: "${UNIVERSITY_DB_URL:?Set UNIVERSITY_DB_URL to the test university_db database}"
: "${UNIVERSITY_DB_USER:?Set UNIVERSITY_DB_USER for the test database}"
: "${UNIVERSITY_DB_PASSWORD:?Set UNIVERSITY_DB_PASSWORD for the test database}"
cd "$SCRIPT_DIR"
exec mvn -B -Dweek10.mysql.integration=true -Dtest=MySqlIntegrationTest test
