# Activity 5: Smart Home event-driven design

This is a worked design example, not a record of a learner's personal project or a production security system. The application behavior below is deliberately simulated.

## Goal and event sources

Show how lighting and security controls can react to switch and sensor events while keeping a visible status and event log.

| Source | Events produced |
|---|---|
| Lights toggle | Lights enabled / disabled |
| Security toggle | Security armed / disarmed |
| Simulated door-sensor button | Door-open detected |
| Clear-log button | Log-clear requested |
| Application clock | Timestamp used when recording an event (not a security signal) |

## Event and handler map

| Event | Listener/controller | Handler behavior |
|---|---|---|
| Lights enabled/disabled | Smart-home UI controller | Update light state, status text and append event log entry |
| Security armed/disarmed | Smart-home UI controller | Update security state and status/log |
| Door opened | Security controller | If armed, report alarm condition; otherwise report ordinary opening |
| Clear log | UI controller | Clear displayed history only; do not alter the simulated device state |

## Flow

```text
user activates a Swing control / simulated sensor
  → JButton source emits ActionEvent
  → registered ActionListener on EDT receives it
  → handler updates simulated state and status/log
  → Swing repaints the view
```

## Prototype implementation note

For a small module, the calculator is the runnable three-plus-handler Swing UI demonstration; it has digit, operator, equals and clear handlers, and is intentionally more focused than adding another window. This design worksheet specifies the practical's smart-home alternative. A next exercise could implement its toggles and door sensor, using `SwingUtilities.invokeLater` at startup and keeping any real device/network work off the EDT. No physical sensors or real home equipment are connected here.

## Potential issues and safeguards

1. **Door event while security is armed:** a demo alert is not a real alarm. Clearly mark the prototype as simulated; real security requires validated sensors, fail-safe behavior and appropriate review.
2. **Slow network/device command blocks the GUI:** never wait synchronously in a Swing handler; perform I/O off the EDT and publish results back on the EDT.
3. **Repeated or stale sensor messages:** include event identity/time in an actual protocol and make handling idempotent where possible; distinguish duplicate reports from new state changes.
4. **Confusing displayed and actual state:** show pending/failure state and never represent an unconfirmed device command as confirmed.

## Extension prompt

Implement one of the events with a `JToggleButton` or `JButton`. For each listener, identify its source, emitted event, handler, affected state and user-visible result. Keep this documentation aligned with code if you add the prototype.
