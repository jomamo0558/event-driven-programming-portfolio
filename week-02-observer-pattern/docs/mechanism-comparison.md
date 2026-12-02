# Comparing Java event-notification mechanisms

| Aspect | Custom Observer (this module) | `java.util.Observer` / `Observable` | `PropertyChangeListener` | JavaFX properties / bindings |
|---|---|---|---|---|
| Status | Current; application-defined | Deprecated since Java 9 | Supported JavaBeans API | Supported JavaFX API (separate OpenJFX dependency in many JDK distributions) |
| Notification | Chosen contract; this example pushes typed immutable snapshot | Commonly pull from source after notification; legacy API also had an object argument | Pushes a `PropertyChangeEvent` with property name and old/new values | Observable values and derived bindings; listeners receive change/invalidation notifications |
| Type shape | Fully controlled and can be domain-typed | Generic `Object` callback | Event values are `Object`; property names are strings | Generic property types and typed bindings |
| Boilerplate | You implement registration, removal and lifecycle policy | JDK supplied list, but restrictive design | `PropertyChangeSupport` manages listener bookkeeping | Framework supplies properties, listeners, binding graph |
| Inheritance | No base-class requirement | Subject must extend `Observable` | No base-class requirement; helper composed into bean | No base-class requirement for properties |
| Thread behavior | Determined by implementation; this sample uses copy-on-write registration but synchronous callback on caller thread | No modern delivery/threading guarantees suitable as a blanket assumption | Support class synchronizes listener bookkeeping, but that does not make bean state or listener callbacks generally thread-safe | JavaFX scene graph/UI updates have JavaFX Application Thread rules; do not assume arbitrary cross-thread mutation is safe |
| Appropriate fit | Domain-specific plain Java events and tailored semantics | Existing legacy code only | JavaBeans/Swing-style property changes | JavaFX UI state and derived values |

## Choosing deliberately

- Use a **custom observer** when a plain-Java domain needs a small, typed event contract and you are prepared to specify lifecycle and concurrency behavior.
- Use **`PropertyChangeSupport`** when interoperating with JavaBeans or existing Swing property-listener conventions; it conveniently supplies old/new property values. It remains supported, not merely a deprecated API, though it is not a universal replacement for every event system.
- Use **JavaFX properties/bindings** for JavaFX view-model state and derived UI values. JavaFX is not bundled in every modern JDK, so a JavaFX project must declare the matching OpenJFX modules/runtime. No JavaFX UI is included here because this activity requires a mechanism comparison, not a GUI, and the plain-Java demos should run without extra modules.
- Avoid `java.util.Observer` / `Observable` in new work. Its deprecation followed long-standing design constraints; do not confuse historical availability with a recommendation.

The distinctions are not simply “thread-safe” versus “not thread-safe.” Collection bookkeeping, state access, callback execution, UI-thread rules, and event delivery are separate concerns. A listener-list implementation alone does not make application state or callbacks safe.
