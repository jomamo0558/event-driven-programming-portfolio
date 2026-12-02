# Design notes and Week 8 outcome map

## What the module demonstrates

| Course outcome | Project evidence | Try it |
|---|---|---|
| 1. Use JavaFX properties to create observable models | `Person` wraps name and age in `StringProperty` and `IntegerProperty`, exposing ordinary getters/setters plus `nameProperty()` / `ageProperty()`. | Edit name and age on **Model & listeners**; the summary label is bound to the properties. |
| 2. Implement change and invalidation listeners | The same name property has an `InvalidationListener` and a `ChangeListener`. The former is a notification that the observable became invalid; the latter receives old/new values. | Change the name twice; assign the same value again and observe that no genuine value-change notification is produced. |
| 3. Create unidirectional and bidirectional bindings | The bindings tab binds a label's text to the source text and binds a `TextField` bidirectionally to a `Slider` using `NumberStringConverter`. | Edit the source and then update the slider from each side of the numeric pair. |
| 4. Build a reactive UI | The capstone binds controls to form-model properties, derives a count and preview, and binds the submit button's disabled state to combined validation. | Try blank name, email without `@`, and a bio longer than 150 characters; then repair them. |

## Design details

The model properties are private and final references, so a caller can observe them without replacing the property object. The age setter enforces a non-negative domain invariant. `RegistrationFormModel` owns computed JavaFX bindings so the validity and display rules can be tested separately from rendering. Validity requires a nonblank name, an email containing `@` with at least one character before it, and a bio no longer than 150 characters. This deliberately compact classroom rule is not a production email validator.

In the listener demo, the invalidation callback prepends a general notice to the output, while the change callback reports the precise old/new values; using both on one observable makes their API distinction visible. Change notifications happen only when the value actually changes. A bound target is owned by its binding: attempting to set the label directly while bound fails, so unbind first if manual ownership is needed. Bidirectional binding permits either endpoint to update the other; the converter bridges a textual representation and numeric slider value.

## Guided exercise and expected observations

1. Run `./run.sh` and open **Model & listeners**. Enter `Ada`; the summary changes without an explicit label update. Enter `20` for age. Invalid/negative age is rejected and a non-integer is visually marked until corrected.
2. Change the name again and inspect the listener text. The change callback states the previous and next values. Re-enter the same value to see why listeners are about value changes rather than keystroke events.
3. In **Bindings**, type `Ada` in the source. The label shows `Ada — observed`. Drag the slider and observe the text field; edit the text field to update the slider. The converter is needed because their value types differ.
4. In **Reactive form**, fill in a name and an email containing `@`. The button becomes enabled only when each rule passes. Change the bio: the count and preview follow immediately; length 151 disables submit again. This is declarative state, not a per-keystroke validation handler.
5. Run `./check.sh` to execute deterministic tests without opening the UI.

## Self-check answers

- Why properties rather than plain fields? Properties expose observable state so JavaFX listeners and bindings can react; conventional accessors still make the model usable as a bean.
- What differs between listener types? Invalidation reports that a dependency needs reevaluation; change reports old and new values (and JavaFX may defer change delivery until an invalidated lazy value is read).
- What does one-way mean? Only source-to-target propagation; the bound target cannot be independently set while bound. Bidirectional binding synchronizes both directions.
- Why a converter? The slider exposes a number while the text field stores characters, so each direction needs a representation conversion.
- Why bind `disableProperty`? The button's availability remains derived from current form state without maintaining a separate mutable flag or writing validation logic in each input event.
