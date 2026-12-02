# Verification record

This file records checks actually performed in the repository environment. A source file being present is not the same as a test passing, a GUI interaction being accepted by an instructor, or a real database connection succeeding.

## Final automated pass

**Date:** 2026-12-02 (sandbox run)
**Command:** `./scripts/check-all.sh` from the repository root
**Result:** all ten module check scripts passed (exit code 0). The pass compiled the plain Java and Swing modules and ran their dependency-free checks, and ran Maven test/package commands for the JavaFX modules. The Week 8 Maven suite reported 5 tests with 0 failures/errors; Week 9 reported 2 with 0 failures/errors; Week 10 reported 4 with 0 failures/errors. The other modules passed their own test/check scripts. Maven package builds succeeded for Weeks 6–10.

Additional checks passed: shell syntax validation for all `.sh` files; XML parsing for project POMs/resources; `git diff --check`; non-empty PNG validation; and a scan for committed credential-like values. No MySQL server or credentials were used.

## Runtime screenshot evidence

Screenshots were captured from actual Swing/JavaFX processes launched in a virtual X11 desktop at 1365 × 900. They document rendering and, where noted, a real interaction. They do not establish local-device behavior or complete acceptance testing.

- [Week 3 Student Portal](evidence/week-03-student-portal.png): Swing dashboard launched in the virtual display.
- [Week 7 Event Lab](evidence/week-07-event-lab.png): event propagation button clicked; the on-screen log shows the action, capture filter and target handler.
- [Week 10 University Management System](evidence/week-10-university-system.png): explicitly selected synthetic demo mode; navigated to Students and displayed two synthetic rows. This is not MySQL evidence.

## Remaining acceptance work

- **Local desktop acceptance:** run each GUI on the target OS/IDE and exercise all controls, keyboard behavior, layouts, accessibility, drag/drop, cancellation and progress. Screenshots in this repo are virtual-display captures and do not replace that check.
- **MySQL integration:** initialize `week-10-university-management-system/src/main/resources/db-schema.sql`, configure the documented environment variables, and verify real database load/save/refresh behavior. The Week 10 automated tests use the mock DAO.
- **Academic review:** compare the implementation against the instructor’s marking rubric, perform the activities yourself, and add only personally observed reflections or locally captured screenshots where required. This repository does not claim personal lab experiences.

## Status definitions

`Automated checks passed` means the reproducible commands above completed successfully. `Runtime screenshot` means a screenshot was captured from a real program process. `Local desktop acceptance` and `MySQL integration` remain distinct checks and are not claimed complete.
