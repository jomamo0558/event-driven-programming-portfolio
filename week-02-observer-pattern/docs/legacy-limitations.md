# Evaluating `java.util.Observer` and `Observable`

The JDK's `java.util.Observer` interface and `java.util.Observable` class are deprecated (since Java 9). This module does **not** compile or run a legacy sample; the limitations can be evaluated without perpetuating obsolete API use. Deprecation is not the same as removal: existing code may still encounter these types, but new designs should use an explicit listener contract or a suitable supported mechanism.

- **Single inheritance constraint:** `Observable` is a concrete class. A class extending it cannot also extend another class. A subject interface plus composition avoids that constraint.
- **Unspecified order:** clients should not rely on observer invocation order. If ordering is part of the domain contract, make it explicit in a custom publisher.
- **`setChanged()` gate:** legacy notification required the protected `setChanged()` signal before `notifyObservers()`. Omitting it silently suppresses the notification, creating a hard-to-diagnose failure mode.
- **Pull-oriented payload:** the no-argument notification path requires observers to inspect/cast the source and call getters; this increases coupling and may not identify which historical update prompted the callback. The overload accepting an object payload does not fix the API's other design constraints.
- **Weak type safety/extensibility:** `Observer.update` uses a generic `Object` payload and the built-in design is awkward to specialize for distinct event types.
- **Concurrency needs deliberate design:** the API's observer management does not provide a robust general concurrency and dispatch policy. Concurrent listener changes/notifications need care; it should not be treated as a thread-safe event framework.

A custom subject can fit the domain, select typed immutable event payloads, document duplicate/removal behavior and dispatch semantics, and use composition. It also creates responsibilities: define concurrency, listener lifetime, exception, and delivery policies. For existing JavaBeans/Swing properties, `PropertyChangeSupport` is often a better fit; for JavaFX UI state, JavaFX properties and bindings are idiomatic.
