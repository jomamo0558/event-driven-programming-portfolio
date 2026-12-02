#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d "${TMPDIR:-/tmp}/week04-swing-demo.XXXXXX")
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
javac -d "$BUILD" "$ROOT"/src/main/java/edu/portfolio/week04/swing/*.java
java -cp "$BUILD" edu.portfolio.week04.swing.ItemListenerDemo
