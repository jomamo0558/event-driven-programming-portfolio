# Learner completion guide — RBCS 7312

This guide supplies concise technical revision answers for the written self-checks. It is not a claim that the student personally performed a classroom exercise. Use the explanations to study, then put any required submitted answers into your own words and add personal observations only when they are true.

## Week 1 — event-driven foundations

1. An **event** is a notification that something happened; the **source** is the object that produces it; a **listener** is registered to receive it; and the **handler** is the code that responds. For a Swing button, the button is the source, an ActionEvent is produced, an ActionListener receives it, and its actionPerformed/lambda body is the handler.
2. One source can have several listeners, such as a sensor notifying a display, logger and alarm controller. A listener can also be registered with several compatible sources.
3. Procedural code normally follows an explicitly written sequence. Event-driven code registers responses and the event system dispatches them when user or system events occur. A program can combine both approaches.
4. A pure calculation function accepts inputs and returns a result without changing UI state. A GUI handler reads controls, calls logic and updates application state or the interface.
5. FIFO means first-in, first-out: the first queued event is the first one removed for processing. An event loop repeatedly takes pending work and dispatches it.
6. Swing's Event Dispatch Thread handles GUI events and component updates. A long-running handler blocks that thread, delaying repainting and input. Slow work should run in SwingWorker/doInBackground; Swing updates should return through done/process on the EDT.
7. A missing listener means the control produces an event but no registered response runs. A wrong-thread update means Swing components are changed outside the EDT. Listener cleanup means unregistering listeners when no longer needed so publishers do not retain obsolete objects.
8. Suitable examples include an ATM, traffic signal, microwave, elevator, smart-home controller, online checkout and game. Identify the event source, event, listener and handler for the chosen example.

## Week 2 — Observer pattern

1. The **Subject** maintains subscribers and notifies them when its state changes. An **Observer** defines the update contract and receives notifications. The interface reduces direct dependencies between publisher and display classes.
2. The weather station retains observers so it can notify them when readings change. With no observers, the model can still update, but no subscriber receives a notification.
3. In a push design, the subject sends a snapshot to each observer. In a pull design, the observer receives a change signal and asks the subject for current state.
4. Removing an observer stops future notifications to that observer. A UI object should unregister when disposed if the publisher may outlive it.
5. Legacy Observable is a class, so a model that extends it cannot extend another class. Its setChanged() requirement can silently prevent notification if omitted; the API also passes a general Object and does not guarantee observer ordering. It is deprecated.
6. A custom typed Observer is suitable for a domain-specific event contract; PropertyChangeListener fits JavaBeans-style properties; JavaFX properties/bindings fit observable UI models. Select based on the framework and type safety needed.
7. CopyOnWriteArrayList supports safe iteration while registrations change, but it does not make arbitrary mutable observer state thread-safe or guarantee that callbacks execute on a GUI thread.

## Week 3 — Swing foundations

1. JFrame is a top-level window; JPanel groups components; layout managers arrange them as the container resizes.
2. FlowLayout places components in a row and wraps as needed; BorderLayout has five regions; GridLayout creates equal-sized cells; combined layouts nest managers to create more complex screens.
3. Swing component creation and mutation should happen on the EDT. SwingUtilities.invokeLater schedules startup on that thread.
4. A blocking EDT handler prevents repaint and input processing. The EDT responsiveness demo intentionally shows the bad blocking case beside a SwingWorker alternative. Run it to observe the difference.
5. The Student Portal is a static mockup; its displayed student data is synthetic and its navigation controls are intentionally not wired.

## Week 4 — Swing event handling

1. ActionListener responds to actions such as button activation. ItemListener responds to selection-state changes. DocumentListener responds to text document insertions, removals and changes.
2. Listener implementations can use a named class, anonymous class, lambda (where the interface is functional), or method reference where signatures match.
3. A counter changes its state in response to button events. A live search uses DocumentListener to filter results whenever text changes.
4. Input validation should give useful feedback and avoid exposing or logging password values. Native dialog behavior should be manually checked on the desktop.

## Week 5 — advanced Swing

1. JList presents a flat collection; JTree represents hierarchical data; JTable displays rows and columns; JTabbedPane groups multiple views.
2. A renderer controls how a cell or list item is painted; it should be fast and avoid file/network I/O because Swing may call it frequently.
3. Menus and toolbars expose commands; dialogs request decisions or show feedback; JFileChooser lets a user select a file.
4. The mini text editor demonstrates basic document actions. Save changes a selected file, so test it with a disposable sample file rather than important personal documents.

## Weeks 6–10 — technical revision

- **Week 6:** JavaFX applications use Application/Stage/Scene. FXML describes a view, and a controller connects UI actions to application behavior. Scene Builder is a visual editor for FXML, not a separate runtime requirement.
- **Week 7:** Event filters run during the capture phase before the target; event handlers run at the target/bubbling phase. Mouse, keyboard, drag-and-drop and custom events are separate interaction patterns.
- **Week 8:** Observable properties notify listeners when values change. Unidirectional binding lets one property follow another; bidirectional binding synchronizes both values.
- **Week 9:** Task and Service move long work away from the JavaFX Application Thread. UI updates must be made through JavaFX task lifecycle handlers or Platform.runLater. Progress and cancellation should be communicated to the user.
- **Week 10:** The capstone separates view, controller and DAO/persistence responsibilities. JavaFX Task performs database work off the UI thread; task callbacks return results to the UI thread; a scheduled executor demonstrates periodic work and must be shut down when the application closes. Verify the producer-consumer requirement against the exact lecturer brief and the code before claiming a specific queue-based implementation.

## Items that require a real personal confirmation

- If you physically performed the Week 1 card-based event-loop simulation, record what role you played and one thing the exercise showed you. If you did not perform it, do not claim that you did.
- Confirm which IDE(s) you actually used. The repository's code does not prove whether you used NetBeans, VS Code or Scene Builder.
- Run each GUI on your own computer if the lecturer expects local screenshots. Do not present repository sandbox screenshots as screenshots from your own laptop.
- Read through these model explanations and rewrite any answers you submit in your own natural wording.
