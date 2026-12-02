#!/bin/sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d)
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
find "$ROOT/src/main/java" "$ROOT/src/test/java" -name '*.java' -print > "$BUILD/sources.txt"
javac -Xlint:all -d "$BUILD/classes" @"$BUILD/sources.txt"
java -Djava.awt.headless=true -cp "$BUILD/classes" edu.portfolio.week05.advancedswing.ExplorerDataTest
printf '%s\n' 'Compilation and headless checks passed.'
