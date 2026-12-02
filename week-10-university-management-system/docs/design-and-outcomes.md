# Design notes and learning-outcome map

## Layer and event flow

- **FXML view** (main-view.fxml) declares navigation, student form, table, dashboard and a producer–consumer event queue panel. It contains no SQL.
- **MainController** handles action events and coordinates view changes. It depends on the UniversityDao interface; it does not create SQL statements or connections.
- **JavaFX properties** on Student provide the TableView's observable column values. The Save button's disableProperty is bound to live form values and program selection. Email validation is client-side feedback, not proof that an address exists.
- **UniversityDao** is the persistence boundary. JdbcUniversityDao uses prepared statements and DatabaseUtil; MockUniversityDao supplies deterministic in-memory synthetic records for offline use.
- **DatabaseUtil / DatabaseConfig** bridge to MySQL using UNIVERSITY_DB_URL, UNIVERSITY_DB_USER and UNIVERSITY_DB_PASSWORD. No passwords are embedded in Java or the example config.

On initial navigation and refresh, the controller starts a JavaFX Task that fetches program and student records. The Save action snapshots field values on the JavaFX Application Thread, then a second Task performs the insert. Task lifecycle handlers (success/failure) update UI state on the JavaFX thread. The dashboard count likewise runs in a Task. All task threads are daemon threads so they do not keep the process alive.

A ScheduledExecutorService ticks every five seconds on its own thread and uses Platform.runLater to update the heartbeat label. Application.stop() calls shutdownNow via the controller, preventing a leaked scheduler when the window closes. The heartbeat is distinct from the count refresh: it demonstrates a scheduled UI update, while count queries occur on dashboard entry, manual refresh and successful save.

## Producer–consumer event queue

The Event Queue navigation view demonstrates a bounded FIFO producer–consumer workflow. Clicking **Produce five events** starts the producer executor, which creates event messages and places them in an ArrayBlockingQueue. A separate consumer executor blocks on take(), removes messages in queue order, and posts visible log updates through Platform.runLater. The queue has a fixed capacity of eight items, so put() naturally applies backpressure if the producer gets ahead of the consumer. The producer and consumer do not call each other directly; they communicate through the queue. Both executors are daemon-backed and are stopped by the controller's shutdown method when the application closes.

## Outcomes (from Week 10 brief)

| Outcome | Where it appears | Evidence/activity |
|---|---|---|
| LO1 — Explain core EDA principles | FXML, controller, DAO, database utility | View emits action events; controller coordinates; persistence is behind an interface and database utility instead of direct view access. |
| LO2 — Implement multithreaded producer-consumer | Event Queue view, BoundedEventQueue service, its FIFO/capacity unit tests and MainController producer/consumer executors | Producer places messages in bounded BlockingQueue; independent consumer takes them; queue capacity and FIFO order are visible in the event log. |
| LO3 — Schedule delayed/fixed-rate work | MainController.startHeartbeat() | Scheduled executor updates dashboard via Platform.runLater at a five-second fixed rate, and is shut down on application exit. |
| LO4 — Event-based component communication | FXML handlers, JavaFX property bindings, Task handlers, producer/consumer queue | Navigation and save are action events; form validation is bound; table values observe model properties; background completion events update status/data; producer and consumer coordinate through the queue. |

## Database and configuration

Run mysql -u YOUR_LOCAL_USER -p < src/main/resources/db-schema.sql to create university_db, programs, and students, plus two synthetic program rows and optional synthetic student examples. Both synthetic student identities use the reserved .invalid domain. program_id is a nullable foreign key (ON DELETE SET NULL); registration numbers and emails are unique. The SQL creates only sample data, not any credential/user account. Supply environment variables in the launching shell. .env.example is documentation with replacement labels, not a secret file to source unchanged.

For credential-free UI smoke testing use ./run.sh -Duniversity.demo=true. For headless automated tests/build use ./check.sh; this does not require a display or database. To expand the exercise, add a program maintenance action through UniversityDao, test duplicate student handling in mock mode, or add cancellation/progress feedback to the load Task.

## Verification notes

The unit tests validate model invariants and mock DAO behavior without requiring JavaFX startup, MySQL, or learner-specific configuration. A successful Maven test/package verifies compilation and tests; it does not establish that a local MySQL server is configured or that the desktop UI has been manually exercised.
