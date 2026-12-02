# Design notes and Week 3 outcome map

## Student Portal screen structure

The Student Portal is a static JFrame with an explicit close operation and a root BorderLayout. The header occupies NORTH, navigation WEST, dashboard CENTER and status strip SOUTH. The navigation and summary cards use GridLayout; the central content uses a vertical BoxLayout stack. Nested panels demonstrate how layout managers can be combined without absolute positioning.

## Component and layout showcase

SwingFoundationsShowcase is a separate runnable activity companion. Its Components tab presents common controls including JLabel, JTextField, JButton, JCheckBox, JRadioButton, JComboBox, JSlider and JProgressBar. Other tabs isolate FlowLayout, BorderLayout and GridLayout, followed by a combined example using BorderLayout, FlowLayout and GridLayout together.

## EDT responsiveness demonstration

EdtResponsivenessDemo has two buttons. The first deliberately sleeps inside an ActionListener, blocking the Event Dispatch Thread so repainting and input are delayed. The second uses SwingWorker.doInBackground for the slow work and SwingWorker.done for the UI update. The first path is intentionally incorrect and exists only to make the problem visible in a controlled classroom example.

## Learning outcome mapping

| Week 3 outcome | Evidence in this module | Check or observation |
| --- | --- | --- |
| Create a Swing application and main window | StudentPortal and SwingFoundationsShowcase create JFrame windows on the EDT. | Automated check validates StudentPortal construction; launch both windows locally. |
| Add and arrange GUI components | Component gallery and Student Portal use standard Swing widgets and nested containers. | Inspect the gallery and portal visually; automated checks do not assert pixel-level appearance. |
| Use common layout managers | Showcase tabs demonstrate FlowLayout, BorderLayout, GridLayout and a combined layout. | Resize the showcase and observe how components are arranged. |
| Follow the EDT rule | Both entry points use SwingUtilities.invokeLater for startup; responsiveness demo shows blocking versus background work. | StudentPortalCheck verifies EDT construction; run EdtResponsivenessDemo and observe the difference. |
| Build a static UI mockup | Student Portal includes header, navigation, cards, updates and footer; controls are intentionally unwired. | The check validates representative content and confirms the buttons have no listeners. |

## EDT notes

Swing component construction and mutation belong on the Event Dispatch Thread. invokeLater schedules application startup on that thread. In an interactive version, long-running work must execute off the EDT (for example with SwingWorker), and resulting component updates must return to the EDT. Never block the EDT with sleeps, file/network I/O or lengthy computation.

## Data and scope boundaries

The Student Portal's names, GPA, credit progress, balance and update messages are synthetic examples. It is a presentation-only screen, not a functioning student information system. The showcase uses demonstration labels and controls only; it does not connect to real student records or external services. Visual and interactive acceptance still requires a local desktop run.
