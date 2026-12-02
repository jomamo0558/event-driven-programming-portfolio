# Design and learning-outcome map

## Weather-station roles

```text
WeatherData (Subject / ConcreteSubject)
  ├─ owns zero or more Observer registrations
  ├─ stores the latest immutable WeatherSnapshot
  └─ pushes a snapshot on setMeasurements()
       ├─ CurrentConditionsDisplay (ConcreteObserver)
       ├─ StatisticsDisplay (ConcreteObserver)
       └─ ForecastDisplay (ConcreteObserver)
```

`Subject` declares registration, removal, and notification. `Observer` is a small typed callback contract. `WeatherData` depends only on that contract, not display implementations. `WeatherSnapshot` is immutable, so recipients see the same coherent event value. The station is instance-based: each instance owns its own observer list and current reading. An empty list and a notification before the first reading are safe no-ops. Duplicate registration is ignored; removal reports whether a registration existed.

This is a **push** design: the subject passes the event snapshot directly. A pull alternative could notify observers with no argument and provide getters on the subject; this saves passing unneeded fields but couples observers to a subject/query API and can observe a later value rather than the event's original value.

The collection is a `CopyOnWriteArrayList`, appropriate for a small list with many notifications and comparatively few registration changes; iteration uses a stable snapshot and tolerates listener changes during a callback. It does **not** make arbitrary observer callback code thread-safe, nor impose callback order. Notifications are synchronous and occur on the thread calling `setMeasurements`. Production systems may require executor dispatch, failure isolation, backpressure, and explicit ordering contracts. The subject holds strong references to listeners: remove observers when their lifetime ends to prevent unintended retention.

The refactoring example demonstrates the same dependency inversion for integer updates. The pre-refactor approach directly constructs/calls label and chart classes inside the model; a third display requires model edits. The refactored model only knows `DataObserver`; label, chart, and logger implementations are added independently and can be tested by registering recording callbacks.

## Outcome alignment

| Course outcome | Evidence in this module |
|---|---|
| 1. Design and implement Observer from scratch | `weather/Observer`, `Subject`, `WeatherData`, snapshot, and three displays |
| 2. Evaluate legacy `Observer` / `Observable` | [`legacy-limitations.md`](legacy-limitations.md) evaluates the API without invoking deprecated classes |
| 3. Create custom event notification with multiple observers | Three weather displays; separate refactor example; registration/removal assertions |
| 4. Compare Java notification approaches | [`mechanism-comparison.md`](mechanism-comparison.md) and runnable JavaBeans property-change demo |

The supplied activity also lists a tightly coupled version as a comparison baseline, so the design description states that dependency before the refactored executable example rather than shipping a second, intentionally coupled program.
