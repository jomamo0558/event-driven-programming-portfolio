#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d "${TMPDIR:-/tmp}/week04-swing-check.XXXXXX")
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
javac -Xlint:all -d "$BUILD" \
  "$ROOT"/src/main/java/edu/portfolio/week04/swing/*.java \
  "$ROOT"/src/test/java/edu/portfolio/week04/swing/RegistrationFormCheck.java
java -ea -Djava.awt.headless=true -cp "$BUILD" edu.portfolio.week04.swing.RegistrationFormCheck
