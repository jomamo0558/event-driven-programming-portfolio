#!/bin/sh
set -eu
MODULE_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD_DIR=$(mktemp -d "${TMPDIR:-/tmp}/week01-build.XXXXXX")
trap 'rm -rf "$BUILD_DIR"' EXIT HUP INT TERM
find "$MODULE_DIR/src/main/java" "$MODULE_DIR/src/test/java" -name '*.java' -print > "$BUILD_DIR/sources.list"
javac -d "$BUILD_DIR/classes" @"$BUILD_DIR/sources.list"
java -ea -cp "$BUILD_DIR/classes" edu.portfolio.week01.SmokeChecks
printf '\nQueue demonstration:\n'
java -cp "$BUILD_DIR/classes" edu.portfolio.week01.queue.EventQueueDemo
