# Design notes and Week 3 outcome map

## Screen structure

The window is a single `JFrame` with an explicit close operation, sensible minimum size, centered initial placement, and a root `BorderLayout`. The header occupies `NORTH`, the navigation rail `WEST`, the dashboard `CENTER`, and the status strip `SOUTH`. Within the header and footer, `BorderLayout` aligns labels and the sign-out affordance. The six navigation items use `GridLayout(6, 1, ...)`; the three equal-width summary cards use `GridLayout(1, 3, ...)`. The central content is a vertical `BoxLayout` stack with explicit struts and a flexible spacer. Each stat card and update row is itself a nested panel.

The restrained navy/blue palette, high-contrast typography, whitespace, muted secondary labels, and small accent rules establish hierarchy without requiring image assets. The UI relies on standard Swing widgets and system sans-serif fonts. It avoids absolute coordinates so layout managers can adapt to resizing.

## Learning outcome mapping

| Week 3 outcome | Evidence in this module | Check or observation |
| --- | --- | --- |
| 1. Create a functional Swing application with a main window | `StudentPortal.main` schedules `createAndShow` with `SwingUtilities.invokeLater`; the method creates a titled `JFrame`, sets close behavior and sizing, installs the dashboard, centers, and displays it. | Runtime prints whether window construction is on the EDT. The check constructs the dashboard tree on the EDT; it intentionally does not create a `JFrame` in headless mode. |
| 2. Add, customize, and arrange GUI components using layout managers | Uses `JFrame`, `JPanel`, `JLabel`, `JButton`, `BorderLayout`, `GridLayout`, `BoxLayout`, nested containers, borders, fonts, colors, and spacing. | Automated check inspects navigation grid and expected components; visual inspection is needed for appearance. |
| 3. Ensure GUI creation and updates happen on the EDT | All window construction originates in `SwingUtilities.invokeLater`; dashboard construction is called only inside that EDT startup method. There is no background work in this static mockup. | `StudentPortalCheck` uses `invokeAndWait` and verifies the EDT at construction. It also contains a runtime guard in the frame-building method. |
| 4. Build a static, non-interactive UI layout | Complete portal mockup with header, sign-out affordance, six navigation buttons, welcome message, three stat cards, four updates, and a bottom status line. Buttons are intentionally unwired. | Automated check confirms buttons have no action listeners and validates representative content. |

## EDT notes

Swing component construction and mutation belong on the Event Dispatch Thread (EDT). `invokeLater` schedules the application startup on that thread; the test uses `invokeAndWait` so its Swing tree is likewise built on the EDT. The UI contains no slow operation. In a future interactive version, long-running work must execute off the EDT (for example with `SwingWorker`), and resulting component updates must return to the EDT. Never block the EDT with sleeps, file/network I/O, or lengthy computation.

## Static prototype boundary

The displayed Jordan identity, GPA, credit progress, balance, term, and update messages are synthetic examples only. This is a presentation-only screen: buttons do not navigate, sign out, fetch data, or change state. No authentication, student records, billing, or persistence is implemented. That boundary is intentional and aligns with Week 3’s static-mockup outcome; event listeners and application behavior are a subsequent step.

## Source and test layout

- `src/main/java/edu/portfolio/week03/swing/StudentPortal.java` — application and dashboard construction.
- `src/test/java/edu/portfolio/week03/swing/StudentPortalCheck.java` — JDK-only, headless component/EDT smoke check.
- `run.sh` — temporary-output compile and graphical launch.
- `check.sh` — temporary-output compile and headless check.
