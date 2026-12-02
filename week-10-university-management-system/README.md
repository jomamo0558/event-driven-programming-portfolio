# Week 10 — University Management System

A JavaFX/Maven capstone applying event-driven design to a small university student registry. It includes FXML navigation, observable JavaFX model properties, bound form validation, asynchronous save/load/count operations, a five-second scheduled dashboard heartbeat, a bounded producer–consumer event queue, and MySQL persistence behind a DAO interface. Package namespace: edu.portfolio.week10.university.

## Run and verify

Requirements: JDK 17+ and Maven 3.8+. The Maven build downloads OpenJFX, MySQL Connector/J, and JUnit on first use.

```sh
./check.sh                         # automated tests and package build; no database needed
UNIVERSITY_DEMO=true ./run.sh      # offline, in-memory synthetic demo data
```

To run against MySQL, copy .env.example only as a reference, set the three environment variables in your shell (do not commit local secrets), import the schema, and launch ./run.sh. Example setup:

```sh
mysql -u YOUR_LOCAL_USER -p < src/main/resources/db-schema.sql
export UNIVERSITY_DB_URL='jdbc:mysql://localhost:3306/university_db?serverTimezone=UTC'
export UNIVERSITY_DB_USER='YOUR_LOCAL_USER'
export UNIVERSITY_DB_PASSWORD='YOUR_LOCAL_PASSWORD'
./run.sh
```

With those variables set, run ./integration-check.sh to execute the opt-in MySQL integration test. It inserts and removes a uniquely named synthetic row. The script fails early when any database variable is missing; do not commit credentials. The repository's sandbox MySQL run is recorded in ../../docs/verification.md.

A graphical desktop is required to interact with the JavaFX app. Demo mode is entirely in-memory and works without MySQL credentials; it seeds two explicitly synthetic fictional rows and allows saving further rows during that process. In MySQL mode, program choices and students load from the database. The save button remains disabled until registration number, first name, last name, valid-looking email and program are provided. Duplicate identifiers are rejected by database uniqueness constraints.

## Producer–consumer demonstration

Open **Event Queue** from the left navigation and select **Produce five events**. The producer places messages in a bounded FIFO queue; a separate consumer thread takes and logs them. The two threads communicate through the queue, and the UI receives consumer updates through Platform.runLater. This makes the producer–consumer outcome directly observable in the capstone rather than relying only on a written explanation.

Runtime evidence is available for both database modes: in-memory demo and sandbox MySQL run with synthetic seed data. These captures document the sandbox environment, not a local desktop or instructor acceptance test.

## Design and outcomes

See docs/design-and-outcomes.md for the layer map, event/thread flow, producer–consumer explanation, guided exercise and outcome mapping. Schema and safe configuration example are in src/main/resources/db-schema.sql and .env.example.
