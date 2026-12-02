#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d "${TMPDIR:-/tmp}/week03-swing-check.XXXXXX")
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
javac -d "$BUILD" \
  "$ROOT/src/main/java/edu/portfolio/week03/swing/StudentPortal.java" \
  "$ROOT/src/test/java/edu/portfolio/week03/swing/StudentPortalCheck.java"
java -Djava.awt.headless=true -cp "$BUILD" edu.portfolio.week03.swing.StudentPortalCheck
