# Event map: find the four components

An **event** is a meaningful occurrence that a program can react to (for example, a button activation, timer tick, or sensor report). An **event source** is the component that produces or announces it. A **listener** registers interest and receives the notification. A **handler** is the code invoked to interpret that event and take an action. In Java these roles can be separate objects or close together: a `JButton` is a source, an `ActionListener` is the listener contract, and the lambda body registered with `addActionListener` is the handler.

```text
physical/user/system change → source creates/notifies event → listener receives it
                                                        ↓
                                                handler takes action
```

The words describe roles, not necessarily four separate physical devices. The person using a system is not usually the software listener: software components receive the notification.

## Worked map: Week 1 calculator

| Role | Example in `EventDrivenCalculator` |
|---|---|
| Source | A digit, operator, equals or clear `JButton` |
| Event | Swing `ActionEvent` emitted when that button is activated |
| Listener | Action listener registered on each button by `addActionListener` |
| Handler | `handleKey(label)` call, which appends a digit, stores an operator, computes, or clears state |

Each button is its own source. A common handler method handles the different button events by receiving the key label. A listener may receive events from multiple sources; one source may notify multiple registered listeners. Event source and listener therefore are not synonyms.

## Activity 1: real-world system scavenger map

These are representative conceptual mappings, not claims about any specific vendor's internal implementation. Events are simplified to make the roles visible.

| System | Event source | Event | Listener | Handler/action |
|---|---|---|---|---|
| ATM | Keypad | PIN digit/button pressed | ATM transaction controller | Append input; on submit, request PIN verification |
| ATM | Card reader | Card inserted/read | Transaction controller | Read card data and start session |
| Microwave | Door sensor | Door opens | Safety controller | Stop heating and inhibit magnetron |
| Traffic signal | Timer/controller clock | Phase duration expires | Signal controller | Advance to next safe signal phase |
| Video game | Keyboard/gamepad | Key pressed or released | Input manager | Update movement/action state for game tick |
| Elevator | Hall-call button | Up/down call pressed | Elevator dispatcher | Register floor request and choose a car |
| Smart home | Motion sensor | Motion detected | Home automation controller | Apply configured light rule (and log event) |
| Online shop | Buy/checkout button | Checkout requested | Order service | Validate cart and initiate payment workflow |
| Social media | Like button | Like toggled | Application service | Record or reverse the user's reaction and update count |
| Self-checkout | Barcode scanner | Item barcode read | Checkout/cart controller | Look up item and add it to the basket |

For a concrete device, the source might emit a hardware or network signal; application software commonly translates that into an event the listener can process. Real systems have safety checks, failures and many more events than this table shows.

## Activity 5 design preview

The [Smart Home design](system-design.md) extends the same map to light and security switches, door sensor, event log and system state. It specifies sources, event names, handler behavior and failure considerations before considering an implementation.

## Check your understanding

1. Why is the keypad a source but not the ATM transaction controller's listener?
2. Could a door-open notification be delivered to both a safety interlock and an event logger? Why?
3. Give one example of a single listener responding to more than one source.
4. Pick another everyday system and complete all four roles; identify any assumption in your mapping.
