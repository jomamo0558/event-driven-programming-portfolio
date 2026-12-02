# Verification record

This file records checks actually performed in the repository environment. A source file being present is not the same as a test passing, a GUI interaction being accepted by an instructor, or a real database connection succeeding.

## Baseline verification completed before intervention

**Date:** 2026-12-02 (sandbox run on the baseline portfolio before the full-intervention branch additions)  
**Command:** ./scripts/check-all.sh from the repository root  
**Result:** all ten baseline module check scripts passed (exit code 0). The pass compiled the plain Java and Swing modules and ran their dependency-free checks, and ran Maven test/package commands for the JavaFX modules. The Week 8 Maven suite reported 5 tests with 0 failures/errors; Week 9 reported 2 with 0 failures/errors; Week 10 reported 4 passing tests and 1 opt-in MySQL test skipped by default, with 0 failures/errors. Maven package builds succeeded for Weeks 6–10.

Additional baseline checks passed: shell syntax validation for all baseline shell scripts; XML parsing for project POMs/resources; whitespace validation; non-empty PNG validation; and a scan for committed credential-like values.

## Week 10 MySQL integration baseline

**Date:** 2026-12-02 (baseline sandbox run)  
**Result:** 1 opt-in JUnit integration test passed against a locally installed MySQL 8.0.46 server using the repository schema and synthetic seed rows. It read programs and students, inserted a uniquely named synthetic row, verified the new count and loaded record, confirmed duplicate registration was rejected, and deleted its test row in a finally cleanup. Credentials were supplied through environment variables and were not committed.

The database-backed GUI was also launched against that sandbox database and navigated to Students in a virtual X11 display. The [Week 10 MySQL sandbox capture](evidence/week-10-university-system-mysql-sandbox.png) shows the two synthetic seeded rows. The [demo-mode capture](evidence/week-10-university-system.png) is a separate in-memory run.

## Existing runtime screenshot evidence

Screenshots were captured from actual Swing/JavaFX processes launched in a virtual X11 desktop at 1365 × 900. They document baseline runs and do not establish local-device behavior or complete acceptance testing.

- [Week 3 Student Portal](evidence/week-03-student-portal.png): Swing dashboard launched in the virtual display.
- [Week 7 Event Lab](evidence/week-07-event-lab.png): event propagation button clicked; the on-screen log shows the action, capture filter and target handler.
- [Week 10 University Management System](evidence/week-10-university-system.png): synthetic demo mode, Students view and two synthetic rows. This is not MySQL evidence.

## Full-intervention branch additions

- Week 1: interactive Smart Home prototype and event-handling pitfalls demonstration, including safe worker-thread-to-EDT marshalling and observer cleanup.
- Week 2: runnable deprecated Observer/Observable comparison.
- Week 3: component/layout showcase and blocking-versus-SwingWorker EDT demonstration; check script compiles all module sources.
- Week 10: bounded FIFO queue extracted into a reusable service, with unit tests for capacity, null rejection and FIFO order.
- Portfolio: ISC license file added and linked from the root README.
- Week 4: counter and live-search demonstrations.
- Week 5: mini text editor with unsaved-change and overwrite confirmation.
- Week 10: integrated bounded FIFO producer–consumer queue view with separate producer and consumer executors, plus unit tests for queue capacity and FIFO order.
- Portfolio documentation: supplied semester reflection, activity inventory, learner completion guide, updated README/outcome map and expanded weekly instructions.

The latest full-intervention branch revision must pass GitHub Actions before these additions are described as build-verified. CI compilation does not automate the visual behavior of every Swing/JavaFX window. No new screenshots have been fabricated.

## Remaining acceptance work

- **Local desktop acceptance:** run each GUI on the target OS/IDE and exercise controls, keyboard behavior, layouts, accessibility, drag/drop, cancellation and progress.
- **Personal confirmation:** confirm whether the physical Week 1 event-loop simulation was performed and which IDE(s) were actually used.
- **Week 10:** use the Event Queue view to observe produced and consumed events; the MySQL integration baseline separately covers CRUD and duplicate rejection.
- **Academic review:** compare the final portfolio against the lecturer's marking rubric and add only personally observed reflections or locally captured screenshots where required.

## Status definitions

Automated checks passed applies only to the exact branch and revision tested. Runtime screenshot means a screenshot was captured from a real program process. The MySQL integration result applies to the documented baseline sandbox run; it does not claim local-device acceptance or instructor approval.
