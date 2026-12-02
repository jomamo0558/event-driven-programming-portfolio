#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d "${TMPDIR:-/tmp}/week03-swing-check.XXXXXX")
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
find "$ROOT/src/main/java" "$ROOT/src/test/java" -name '*.java' -print > "$BUILD/sources.txt"
javac -d "$BUILD" @"$BUILD/sources.txt"
java -Djava.awt.headless=true -cp "$BUILD" edu.portfolio.week03.swing.StudentPortalCheck
