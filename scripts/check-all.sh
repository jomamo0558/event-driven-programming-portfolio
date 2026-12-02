#!/usr/bin/env sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
cd "$ROOT"
failures=0
for module in \
  week-01-event-driven-foundations \
  week-02-observer-pattern \
  week-03-swing-foundations \
  week-04-swing-event-handling \
  week-05-advanced-swing \
  week-06-javafx-foundations \
  week-07-javafx-events \
  week-08-javafx-bindings \
  week-09-javafx-asynchronous \
  week-10-university-management-system
do
  printf '\n===== %s =====\n' "$module"
  if [ ! -x "$module/check.sh" ]; then
    echo "Missing or non-executable check script: $module/check.sh" >&2
    failures=$((failures + 1))
    continue
  fi
  if (cd "$module" && ./check.sh); then
    echo "PASS: $module"
  else
    code=$?
    echo "FAIL: $module (exit $code)" >&2
    failures=$((failures + 1))
  fi
done
printf '\n'
if [ "$failures" -gt 0 ]; then
  printf '%s module check(s) failed.\n' "$failures" >&2
  exit 1
fi
printf 'All 10 module checks passed. GUI and real-database acceptance are separate manual checks.\n'
