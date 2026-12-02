# Design notes and Week 9 outcome map

## Learning outcomes in the project

| Course outcome | Project evidence | Try it |
|---|---|---|
| LO1 — Identify operations that freeze the UI | The first tab deliberately calls `Thread.sleep` in a button handler on the JavaFX Application Thread. | Click it, then attempt to move or resize the window during the pause. Explain which event loop cannot run. |
| LO2 — Implement background work with `Task` and `Service` | The second tab starts a one-use `Task`; the fourth uses a reusable `Service` whose `createTask()` makes a fresh task on restart. | Start the Task, cancel it, then run again. In Service, cancel a sync and start it again; also allow one run to complete. |
| LO3 — Safely update the UI | Background work communicates through Task's `updateMessage` / `updateProgress` properties. JavaFX lifecycle handlers update controls on the JavaFX Application Thread. | Inspect the bound properties and completion handlers. Notice that worker code never directly modifies a control. |
| LO4 — Provide progress feedback | The third tab binds a `ProgressBar` and label to Task properties; Service exposes status and lifecycle feedback with a spinner. | Observe determinate progress and message changes, plus the Service's indeterminate indicator. |

## Threading and design decisions

JavaFX controls belong to the JavaFX Application Thread. Activity 1 intentionally violates the responsiveness principle (but not control-thread ownership): its sleep blocks event dispatch and painting, making the whole window appear frozen. All other simulated work runs in a daemon worker thread. The UI never waits for that work.

`Task` is single-use. Its `call()` method performs work off-thread; the supported `updateMessage()` and `updateProgress()` methods publish task state for observers without direct control access. UI controls bind to those properties. Task event handlers such as success, failure, and cancellation run on the JavaFX Application Thread; it is therefore unnecessary to wrap their control changes in `Platform.runLater()`. `Platform.runLater()` remains a valid mechanism for posting an arbitrary UI action from a background thread, but it is not the preferred mechanism for Task progress.

`Service` is reusable and manages task creation and execution. `restart()` cancels any active execution and starts a new one. Cancellation is cooperative: `cancel(true)` requests cancellation and may interrupt a sleeping worker; loops should check `isCancelled()` and blocking operations should handle interruption. The simulation checks cancellation between steps, and `Thread.sleep` is interruptible. A production network/file operation must additionally close or cancel its underlying I/O resource when appropriate.

All simulated activities use a fixed 40-step plan with 75 ms delay per step (about three seconds of work, excluding scheduling overhead). No network service or real dataset is involved. `SyntheticWorkPlan` holds validated progress/duration math so its bounds can be tested independently of JavaFX startup and a display server.

## Guided activity and discussion

1. Run `./run.sh` and click the freeze demo. Observe that a status assignment before a blocking call may not paint before the handler returns; the visual freeze includes both repaint delay and unprocessed input.
2. Use the Task tab. While it runs, move the window. Cancel and restart. Review why a Task instance cannot be executed a second time.
3. Start progress work and watch its bar/message. The UI values derive from Task properties rather than worker-thread access to controls. Completion unbinds properties before assigning final text.
4. Try Service cancellation, immediate restart, and successful completion. Compare its reusable lifecycle to Task's one-shot lifecycle.
5. Run `./check.sh`; tests cover the synthetic plan's estimated duration, progress fractions, and invalid boundaries without initializing JavaFX's UI toolkit.

## Self-check answers

- **Why does the freeze demo stop responding?** The JavaFX Application Thread is occupied by the sleep in the event handler; it cannot dispatch input or process repaint requests until the handler returns.
- **Why use Task?** It packages one background computation and its observable lifecycle/state. Its `call()` runs off the UI thread, while its observable properties and lifecycle events are designed for JavaFX.
- **When is `Platform.runLater()` needed?** Use it to enqueue arbitrary control-related work from a background thread. Task progress/status should ordinarily use `updateProgress()` / `updateMessage()` and properties; lifecycle event handlers already run on the UI thread.
- **Why unbind before assigning a final status?** A bound property is controlled by its source binding, so a manual value assignment is invalid until the binding is removed.
- **What does Service add?** It owns the lifecycle of fresh Task instances and can restart; a Task instance itself is not reusable.
- **How should cancellation work?** Request cancellation, then have the worker cooperate by checking cancellation state and responding to interrupts or cancelling the underlying blocking operation.
