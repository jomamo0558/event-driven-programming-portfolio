# Design and Week 5 outcome map

## Architecture

`AdvancedSwingExplorer` owns the Swing view and event wiring; `ExplorerData` owns immutable synthetic domain records and predictable path navigation. Components are built on the Swing Event Dispatch Thread. The tree/table relationship is intentionally easy to follow: `TreeSelectionListener` chooses a folder path and calls `loadFolder`; that method clears and repopulates the `DefaultTableModel`, then refreshes location and status labels. A table double-click enters a directory row or previews a synthetic file record. Home and Up use bounded, normalized in-memory paths. No recursive scan or filesystem-derived tree is performed.

The project uses a small number of purpose-specific classes rather than separate demonstration windows, so learners can see the advanced components working together. The contacts and student tabs isolate familiar tasks without duplicating the application shell. Swing renderer instances are reused by the component during painting; conditional renderers preserve selection foreground and avoid expensive I/O.

## Concrete activity correspondence

| Guide activity | Implementation here | Practice outcome |
| --- | --- | --- |
| 1. JList + custom renderer | Contacts tab, status/detail renderer, `ListSelectionListener` checks `getValueIsAdjusting()` | LO1, LO2 |
| 2. JTable | Student records tab with typed model columns, Name/Grade edit policy, add/delete dialogs | LO1 |
| 2. Conditional GPA renderer | GPA below 3.0 is red; other values green; selection styling is retained | LO2 |
| 3. JTree + JTabbedPane | Explorer folder tree and Settings & notes nested tabs | LO1 |
| 4. Menus, toolbar, dialogs | File/View/Help menus, Home/Up/Refresh toolbar, `JOptionPane`, in-app sample open, confirmed `JFileChooser` save | LO3 |
| 5. Multi-pane capstone | Resizable tree/table explorer, model update from tree selection, double-click navigation, status bar and popup menu | LO1–LO4 |

## Learning outcomes

1. **Advanced Swing components:** JList is used for a selectable one-dimensional contact collection; JTable for row/column student and file metadata; JTree for folder hierarchy; JTabbedPane groups views; JScrollPane supplies scrolling.
2. **Custom renderers:** the contact renderer draws status cues/details; the JTable GPA renderer uses a threshold for conditional emphasis. Rendering is presentation-only and does not mutate model values.
3. **Dialogs, menus, toolbars:** JMenuBar/JMenu/JMenuItem organize actions; JToolBar exposes navigation; JOptionPane supplies input, confirmation, information, and error feedback; JFileChooser lets the user explicitly choose a notes-save destination.
4. **Multi-pane navigation:** JSplitPane combines hierarchical navigation and tabular contents. Tree events update the same table model used by the file pane, while double-click and toolbar/menu commands provide alternate navigation.

## Data and safety boundaries

The explorer's `/Home` tree is an in-memory teaching model with fixed folder and item entries. It does not use `user.home`, `File.listFiles`, or inspect the machine. Contact/student values and all displayed file names, sizes, dates, and preview text are synthetic. “Open sample text” uses embedded sample strings. Saving notes is a separate, explicit local write: the user selects a location through JFileChooser and confirms the path before `Files.writeString` runs. The browser itself does not create, rename, delete, or open local files.

## Suggested event flow to trace

1. Select **Home → Documents** in the tree.
2. Follow the tree-selection callback to `loadFolder("/Home/Documents")`.
3. Observe `filesModel.setRowCount(0)` before the new entries are inserted.
4. Double-click a directory entry to navigate; double-click a sample file to update the preview.
5. In Student records, edit Name/Grade, then compare the low-GPA color cue. Select a row before Delete to see the confirmation flow.
6. In Contacts, drag-select across rows and note that detail feedback waits until selection is final.

The project check verifies model/data behavior, not GUI pixels or native dialog behavior. Manual exploration requires a desktop session.
