# Week 5 self-check

Use the running app and source to answer these questions in your own words; this file does not claim a learner's personal completion or reflection.

1. Which view is the best fit for a flat set of selectable contacts, and which view expresses nested folders? Explain the difference between their data shapes.
2. What does `DefaultTableModel` own, and what does `JTable` do? Why is the table wrapped in a `JScrollPane`?
3. Find the `setCellRenderer` calls. Which value does each renderer inspect, and why should renderer code avoid I/O or costly work?
4. Why does the Contacts listener ignore events while `getValueIsAdjusting()` is true?
5. Follow the tree selection event into `loadFolder`. What prevents old rows from remaining when a new location is selected?
6. Which model columns are editable? Where is that policy defined?
7. Identify the File, View, and Help menus, toolbar buttons, confirmation dialog, and file chooser. What explicit step precedes writing a local notes file?
8. How do the Home and Up actions behave at the in-memory root?
9. What is synthetic in this demo, and what deliberately is not implemented as a real disk browser?

## Check expected from code

- `/Home` lists three folders and two synthetic file entries; `/Home/Documents` has three entries.
- The tree and table coordinate through a tree-selection listener and a shared table model.
- Student records include a GPA below 3.0 for conditional rendering.
- The contacts include Online, Away, and Offline examples.
- The capstone browse view never scans local folders; native local writing is limited to the user-confirmed notes save.
- `./check.sh` covers path normalization/parent behavior and sample data counts/conditions; it does not test window layout or automate dialogs.
