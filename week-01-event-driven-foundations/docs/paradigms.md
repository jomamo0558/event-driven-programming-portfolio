# Compare the programming paradigms

A paradigm is a way to organize computation. These approaches can be combined in one application; the comparison is about which idea is guiding a section of code.

| Aspect | Procedural | Event-driven | Functional |
|---|---|---|---|
| Main organizing idea | Ordered instructions and procedures | Events trigger registered responses | Transform values with functions; favor immutable data and limited side effects |
| Typical control flow | Program calls each step in a planned sequence | Framework/event loop dispatches when inputs arrive | Data flows through function calls/composition |
| Week 1 example | `ProceduralCalculator.main`: prompt, parse, calculate, print | `EventDrivenCalculator`: wait for any button activation and react | `CalculatorMath.calculate`: input values and operator yield a result without mutating UI state |
| Strength | Clear for batch jobs and simple linear tasks | Natural for interactive UI, sensors and asynchronous input | Easier reasoning/testing for deterministic transformations; reusable composition |
| Trade-off | Fixed order can be awkward for user-driven interaction | Many possible event orders; state and timing bugs need care | Pure functional style alone does not receive UI input or perform visible effects |

## Same task, different flow

The console example blocks at each prompt: it asks for left operand, then operator, then right operand. `main` controls that sequence. A malformed input ends the current attempt with a useful message. It is simple and appropriate for a one-shot calculation, but does not let a person click around or edit prior input in arbitrary order.

The Swing calculator sets up its controls once and then returns to the event loop. User activation determines which registered handler runs next. The user can clear and perform another calculation without restarting. This reactive organization matches a GUI, although the handler still needs careful state management, validation and fast execution. For chained operators this teaching calculator evaluates one pair at a time; it does not implement conventional precedence or a full expression parser.

The functional `CalculatorMath.calculate(left, operator, right)` is a small pure-style operation: the same arguments produce the same result, and it does not update a label or change calculator fields. Division by zero and unsupported operators are explicit errors. The Swing handler performs side effects (reading/writing the display and storing interaction state), and delegates arithmetic to that deterministic core. Thus functional techniques complement, rather than replace, event-driven control.

## Guided reflection (Activity 3)

Use the code to answer in your own words:

- Which version lets a user choose the interaction order, and what enables that?
- What happens after invalid text in the console versus division by zero in the GUI?
- Which is preferable for a one-time batch calculation? Which for an interactive desktop calculator? Explain the use case rather than claiming one paradigm is always superior.
- How many event sources appear in the GUI, and where is their listener registered?
- What should stay outside a short UI event handler?
