# Design and Week 5 outcome map

## Architecture

AdvancedSwingExplorer owns the Swing view and event wiring; ExplorerData owns immutable synthetic domain records and predictable path navigation. Components are built on the Swing Event Dispatch Thread. Tree selection chooses a folder path and repopulates the table model; double-click and toolbar/menu commands provide alternate navigation. The contacts and student tabs isolate familiar tasks without duplicating the application shell.

## Concrete activity correspondence

| Guide activity | Implementation here | Practice outcome |
| --- | --- | --- |
| JList + custom renderer | Contacts tab, status/detail renderer and ListSelectionListener | Select and render a one-dimensional collection |
| JTable | Student records tab with typed model columns, Name/Grade edit policy and dialogs | Display and edit tabular records |
| Conditional renderer | GPA renderer applies a threshold while retaining selection styling | Separate presentation from model values |
| JTree + JTabbedPane | Explorer folder tree and Settings & notes nested tabs | Navigate hierarchy and group views |
| Menus, toolbar, dialogs | File/View/Help menus, navigation toolbar, JOptionPane and JFileChooser | Organise commands and gather user decisions |
| Multi-pane capstone | Resizable tree/table explorer, model updates, double-click navigation, status bar and popup menu | Coordinate several Swing components |
| Mini text editor | MiniTextEditor uses JTextArea, New/Open/Save/Save As/Exit menu actions, JFileChooser and error dialog | Apply event handlers to a simple document workflow |

## Learning outcomes

The explorer demonstrates JList, JTable, JTree, JTabbedPane, JScrollPane, custom renderers and multi-pane navigation. JMenuBar/JMenu/JMenuItem organise actions; JToolBar exposes navigation; JOptionPane supplies feedback; JFileChooser allows explicit file selection. MiniTextEditor is a separate focused application so the editor activity is easy to locate and run.

## Data and safety boundaries

The explorer uses a fixed in-memory teaching filesystem and synthetic contact/student values; it does not scan the host filesystem. Its save-notes action writes only to a location explicitly selected and confirmed by the user. MiniTextEditor likewise reads or writes only a path selected through JFileChooser. The text editor is a small exercise, not a full-featured editor with autosave, recovery or rich-text support.

## Suggested event flow to trace

1. Select a folder in the explorer tree and observe the table update.
2. Double-click a directory or sample file to navigate or preview it.
3. Edit a student record and compare the conditional GPA renderer.
4. In MiniTextEditor, create text, save it to a chosen file, reopen it and use Save As to choose another location.
5. In Contacts, drag-select across rows and note that detail feedback waits until selection is final.

The project check verifies model/data behavior and compilation, not GUI pixels or native dialog behavior. Manual exploration requires a desktop session.
