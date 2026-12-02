#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
BUILD_DIR=$(mktemp -d)
trap 'rm -rf "$BUILD_DIR"' EXIT HUP INT TERM
mkdir -p "$BUILD_DIR/classes"
find "$ROOT/src/main/java" "$ROOT/src/test/java" -name '*.java' -print > "$BUILD_DIR/sources.txt"
javac -d "$BUILD_DIR/classes" @"$BUILD_DIR/sources.txt"
java -ea -cp "$BUILD_DIR/classes" edu.portfolio.week02.ObserverChecks
printf '\n--- Weather station (synthetic data) ---\n'
java -cp "$BUILD_DIR/classes" edu.portfolio.week02.weather.WeatherStationMain
printf '\n--- Refactored notification demo ---\n'
java -cp "$BUILD_DIR/classes" edu.portfolio.week02.refactor.RefactoredMain
printf '\n--- PropertyChangeListener demo ---\n'
java -cp "$BUILD_DIR/classes" edu.portfolio.week02.comparison.PropertyChangeDemo
