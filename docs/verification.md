# Verification record

This file records checks actually performed in the repository environment. A source file being present is not the same as a test passing, a GUI interaction being accepted by an instructor, or a real database connection succeeding.

## Previously completed verification

**Date:** 2026-12-02 (sandbox run on the baseline portfolio before the full-intervention branch additions)  
**Command:** ./scripts/check-all.sh from the repository root  
**Result:** all ten baseline module check scripts passed (exit code 0). The pass compiled the plain Java and Swing modules and ran their dependency-free checks, and ran Maven test/package commands for the JavaFX modules. The Week 8 Maven suite reported 5 tests with 0 failures/errors; Week 9 reported 2 with 0 failures/errors; Week 10 reported 4 passing tests and 1 opt-in MySQL test skipped by default, with 0 failures/errors. Maven package builds succeeded for Weeks 6–10.

Additional baseline checks passed: shell syntax validation for all baseline shell scripts; XML parsing for project POMs/resources; whitespace validation; non-empty PNG validation; and a scan for committed credential-like values.

## Week 10 MySQL integration

**Date:** 2026-12-02 (baseline sandbox run)  
**Result:** 1 opt-in JUnit integration test passed against a locally installed MySQL 8.0.46 server using the repository schema and synthetic seed rows. It read programs and students, inserted a uniquely named synthetic row, verified the new count and loaded record, confirmed duplicate registration was rejected, and deleted its test row in a finally cleanup. Credentials were supplied through environment variables and were not committed.

The database-backed GUI was also launched against that sandbox database and navigated to Students in a virtual X11 display. The [Week 10 MySQL sandbox capture](evidence/week-10-university-system-mysql-sandbox.png) shows the two synthetic seeded rows. The [demo-mode capture](evidence/week-10-university-system.png) is a separate in-memory run.

## Runtime screenshot evidence

Screenshots were captured from actual Swing/JavaFX processes launched in a virtual X11 desktop at 1365 × 900. They document the baseline runs and do not establish local-device behavior or complete acceptance testing.

- [Week 3 Student Portal](evidence/week-03-student-portal.png): Swing dashboard launched in the virtual display.
- [Week 7 Event Lab](evidence/week-07-event-lab.png): event propagation button clicked; the on-screen log shows the action, capture filter and target handler.
- [Week 10 University Management System](evidence/week-10-university-system.png): synthetic demo mode, Students view and two synthetic rows. This is not MySQL evidence.

## Full-intervention branch verification status

The following additions have been made on the separate portfolio/full-intervention branch since the baseline verification above:

- Week 1: Smart Home prototype and event-handling pitfalls demonstration.
- Week 2: runnable deprecated Observer/Observable comparison.
- Week 3: component and layout showcase; the module check script was expanded to compile all module sources.
- Week 4: counter and live-search demonstrations.
- Week 5: mini text editor.
- Portfolio documentation: semester reflection, activity inventory, updated README and outcome map, and expanded weekly instructions.

**These branch additions have not yet been run through the complete check suite in this record.** The branch must pass ./scripts/check-all.sh before the new code is described as verified. The GUI demonstrations also require manual interaction in a graphical desktop; no new screenshots have been fabricated.

## Remaining acceptance work

- **Local desktop acceptance:** run each GUI on the target OS/IDE and exercise controls, keyboard behavior, layouts, accessibility, drag/drop, cancellation and progress.
- **Week 1 and Week 2 personal work:** complete self-assessment responses and any physical event-loop simulation/reflection in the student's own words.
- **IDE-specific work:** only claim NetBeans, VS Code or Scene Builder usage if it actually occurred.
- **Week 10:** the baseline sandbox test covers MySQL CRUD and duplicate rejection; confirm the producer/consumer and event communication learning outcomes against the lecturer's exact assessment criteria.
- **Academic review:** compare the final portfolio against the marking rubric and add only personally observed reflections or locally captured screenshots where required.

## Status definitions

Automated checks passed applies only to the exact branch and revision tested. Runtime screenshot means a screenshot was captured from a real program process. The baseline MySQL integration result applies to the documented sandbox run; it does not claim local-device acceptance or instructor approval.
