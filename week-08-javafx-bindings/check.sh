#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")"
command -v mvn >/dev/null 2>&1 || { echo 'Maven is required (3.8+). Install Maven and rerun ./check.sh.' >&2; exit 127; }
mvn -B test package
