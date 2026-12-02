# Event queue, event loop and Swing EDT

An **event queue** holds notifications waiting to be handled. An **event loop** repeatedly takes an available event, dispatches it to the appropriate listener/handler, then checks for more work. For the simplified model in this module, arrivals are appended at the tail and handled from the head: FIFO (first in, first out). Dispatch is one event at a time in this model.

```text
sources → [event queue: A, B, C] → event loop takes A
                                  → listener/handler for A
                                  → take B, then C, repeat
```

The event loop is not an infinite tight loop in the teaching code. `EventQueueDemo` makes the order visible with a queue and a `dispatchOne` operation; its `drainNames` repeatedly dispatches until the queue is empty. This is an explanatory model, not Swing's internal queue implementation.

## Physical simulation (Activity 2)

Use ten labeled paper cards: Button A clicked, Button B clicked, text field updated, timer fired, window resized, checkbox selected, menu clicked, key pressed, mouse moved, Button A clicked again.

1. Put cards face down in an event-source area; move them, in order, into a queue area.
2. Take the oldest queued card, name a listener and handler, and move it into a processed area. Repeat. This demonstrates source → queued event → dispatch → handler.
3. Put several cards in a row and process left to right. FIFO is the assumed policy for this exercise; real GUI systems may have event-specific policies and coalescing.
4. Hold the first card to represent a slow handler while others wait. The waiting cards represent delayed responsiveness, not lost events by necessity. Discuss the UI's delayed repaint, input handling and user perception.

Run `java -cp <build-dir> edu.portfolio.week01.queue.EventQueueDemo` after compiling. Its fixed sample sequence is synthetic, deterministic teaching data.

## Swing and the Event Dispatch Thread

Swing schedules GUI event handling and most component updates on a single thread called the Event Dispatch Thread (EDT). `EventDrivenCalculator.main` uses `SwingUtilities.invokeLater` to construct and show the window on that thread. Button listeners run on the EDT; their work should finish quickly. The EDT services event handling and painting, so a long operation or `Thread.sleep(5000)` in a listener prevents it from servicing other work. Events may wait; repainting and moving/resizing can appear frozen.

`NonBlockingWorkDemo` illustrates the repair with `SwingWorker`: `doInBackground` performs slow work away from the EDT; `done` returns to the EDT to update controls. For other designs, background results should be marshaled to Swing using `SwingUtilities.invokeLater`. Do not update Swing components directly from arbitrary worker threads. A real slow operation should also support cancellation, error reporting, and resource/time limits.

## Activity 4: debugging checklist

| Bug pattern | Cause and symptom | Corrective approach |
|---|---|---|
| Blocking EDT | Sleep/network/I/O in a listener makes UI stop responding | Move long work to a worker; publish UI updates on EDT |
| Missing listener | Button is visible but activation has no effect | Register an appropriate listener and verify it is attached to the intended source |
| Wrong-thread update | Worker changes Swing component state directly | Marshal the change to EDT (for example `SwingWorker.done`) |
| Retained references | A removed component remains reachable from a collection | Remove it from the UI and clear/remove application references when no longer needed |

## Self-check

What happens to a second click while the EDT is occupied? Why does a thread-safe background task still need EDT updates? Is a longer handler always wrong? (No: short local calculations are fine; duration and responsiveness matter.)
