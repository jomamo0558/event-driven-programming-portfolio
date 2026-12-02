#!/bin/sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD=$(mktemp -d)
trap 'rm -rf "$BUILD"' EXIT HUP INT TERM
find "$ROOT/src/main/java" -name '*.java' -print > "$BUILD/sources.txt"
javac -d "$BUILD/classes" @"$BUILD/sources.txt"
exec java -cp "$BUILD/classes" edu.portfolio.week05.advancedswing.AdvancedSwingExplorer
