# Self-assessment prompts

Use these as prompts for your own notes; no learner answers or personal experience are pre-filled.

1. Draw the four Observer roles and arrows. What is the Subject's responsibility, and what does the interface boundary buy?
2. Why does `WeatherData` retain observers? What happens when the list is empty?
3. Trace one pushed `WeatherSnapshot` from `setMeasurements` to each display. How would a pull contract differ?
4. What happens when an observer is removed? Why should a UI component unregister when it is disposed?
5. Why does making `Observable` a class restrict inheritance? Explain the `setChanged()` trap and unspecified ordering.
6. Compare a domain-specific typed callback, JavaBeans `PropertyChangeListener`, and JavaFX binding. Which would you select for a plain model, existing Swing bean, and JavaFX view model, and why?
7. What does `CopyOnWriteArrayList` protect in this example? What thread-safety guarantees does it not provide?
8. Add a test for an observer that removes itself during a callback. Decide and document whether that observer receives the current event.

### Outcome checklist

- [ ] I can define Subject and Observer contracts and implement concrete roles.
- [ ] I can explain the legacy API's key limitations and deprecation.
- [ ] I can register multiple listeners, notify them, remove one, and test each behavior.
- [ ] I can distinguish the four mechanisms and defend a context-appropriate choice.


For concise technical revision explanations, see the [learner completion guide](../../docs/learner-completion-guide.md). Draw and label your own UML diagram where your lecturer requires a hand-drawn submission.
