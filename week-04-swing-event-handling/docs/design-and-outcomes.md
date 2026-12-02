# Design notes and Week 4 outcome map

## Scope

The deliverable centers on the course's Activity 5 registration form: name, email, password, grouped role radio buttons, interest checkboxes, country combo box, comments, Submit, Clear, Exit, and status feedback. The form is implemented with ordinary Swing layout managers rather than generated GUI-builder code, so component construction and event wiring remain visible to read. Validation happens on Submit, while name/email feedback is also updated as their documents change. No database, persistence, authentication, email sending, or remote service is implied.

## Outcomes

| Course outcome | Implementation evidence |
| --- | --- |
| 1. Implement `ActionListener` with multiple techniques | `RegistrationForm` uses a named `SubmitListener`, anonymous `ActionListener` for Clear, lambda for Exit, and method reference for Enter-to-submit. `ItemListenerDemo` independently presents four buttons, including a method reference. |
| 2. Handle checkboxes, radio buttons, and text-field state | One `ItemListenerDemo.SharedSelectionListener` instance attaches to all role radios and interest checkboxes. A `DocumentListener` watches name and email documents for immediate validation feedback. |
| 3. Differentiate listener interfaces | Action events invoke deliberate actions; item events react to selected state; document events react to text insertion, removal, or style change. The standalone demo makes the shared item-listener instance explicit. |
| 4. Build an interactive Swing application | The registration screen gathers choices, validates input, reports errors, summarizes success, and clears all controls. Keyboard Enter submits and Escape clears. |

The supplied guide includes additional counter, pizza calculator, live search, drawing, and keyboard-mover activities. This portfolio task specifically requests a usable registration form and listener technique examples; those unrelated standalone apps are not represented as completed work here.

## Validation and event flow

1. Swing creates the form and its window on the EDT.
2. `DocumentListener` refreshes a non-blocking name/email hint as the user types. It implements all three required callbacks; it does not modify the watched documents from inside the callback.
3. One shared `ItemListener` receives selection-state changes. It reports only the `SELECTED` transition so deselection of a radio button does not produce confusing duplicate status text.
4. Submit trims name and email, checks nonblank name, a modest email shape, and a minimum of eight password characters. It uses `JPasswordField.getPassword()` and clears its temporary character array after checking. Password data is deliberately omitted from `RegistrationData`.
5. Success stores an immutable, non-secret summary in memory and displays a confirmation dialog when a graphical environment exists. No information is written to disk or sent anywhere.
6. Clear resets text, password, radio, checkbox, dropdown, comment, and submission state. Exit asks for confirmation in a graphical session.

The email rule is a classroom sanity check, not full standards-compliant email verification. Client-side validation is not a substitute for server-side validation in a real service.

## Try it manually

With a graphical desktop, start `./run.sh`. Submit an empty form and observe the validation feedback. Enter a name and plausible email to see live document feedback; try a password shorter than eight characters and then a longer one. Select a role and any combination of interests, change the country, enter comments, and submit. Verify the confirmation includes these choices but no password. Use Clear, Enter from a text field, Escape, and Exit to explore action events and keyboard bindings. Run `./run-listener-demo.sh` to compare the four ActionListener styles.

Automated assertions run in headless mode against actual Swing controls on the EDT. They do not synthesize all listener classes or display native dialogs; see README for limits.
