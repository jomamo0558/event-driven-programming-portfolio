#!/usr/bin/env sh
set -eu
SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
cd "$SCRIPT_DIR"
command -v mvn >/dev/null 2>&1 || { echo "Maven (mvn) is required." >&2; exit 127; }
exec mvn javafx:run "$@"
