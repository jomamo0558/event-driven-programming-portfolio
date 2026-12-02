package edu.portfolio.week05.advancedswing;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** A minimal text editor exercise demonstrating menus, dialogs and document actions. */
public final class MiniTextEditor {
    private final JFrame frame = new JFrame("Week 5 - Mini Text Editor");
    private final JTextArea editor = new JTextArea();
    private Path currentFile;
    private boolean modified;
    private boolean loading;

    private MiniTextEditor() {
        frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        editor.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { markModified(); }
            public void removeUpdate(DocumentEvent e) { markModified(); }
            public void changedUpdate(DocumentEvent e) { markModified(); }
        });
        frame.add(new JScrollPane(editor), BorderLayout.CENTER);
        frame.setJMenuBar(createMenuBar());
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosing(java.awt.event.WindowEvent e) { exitEditor(); }
        });
        frame.setSize(720, 480);
        frame.setLocationRelativeTo(null);
        updateTitle();
        frame.setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem fresh = new JMenuItem("New");
        JMenuItem open = new JMenuItem("Open...");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem saveAs = new JMenuItem("Save As...");
        JMenuItem exit = new JMenuItem("Exit");
        fresh.addActionListener(e -> newDocument());
        open.addActionListener(e -> openFile());
        save.addActionListener(e -> saveFile(false));
        saveAs.addActionListener(e -> saveFile(true));
        exit.addActionListener(e -> exitEditor());
        file.add(fresh); file.add(open); file.add(save); file.add(saveAs);
        file.addSeparator(); file.add(exit);
        bar.add(file);
        return bar;
    }

    private void markModified() {
        if (!loading) {
            modified = true;
            updateTitle();
        }
    }

    private void updateTitle() {
        String name = currentFile == null ? "Untitled" : currentFile.getFileName().toString();
        frame.setTitle("Week 5 - " + name + (modified ? " *" : ""));
    }

    private boolean confirmDiscard() {
        if (!modified) return true;
        int choice = JOptionPane.showConfirmDialog(frame,
                "Discard unsaved changes?", "Unsaved changes",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        return choice == JOptionPane.YES_OPTION;
    }

    private void newDocument() {
        if (!confirmDiscard()) return;
        loading = true;
        editor.setText("");
        loading = false;
        currentFile = null;
        modified = false;
        updateTitle();
    }

    private void openFile() {
        if (!confirmDiscard()) return;
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        Path selected = chooser.getSelectedFile().toPath();
        try {
            String contents = Files.readString(selected, StandardCharsets.UTF_8);
            loading = true;
            editor.setText(contents);
            loading = false;
            currentFile = selected;
            modified = false;
            updateTitle();
        } catch (IOException ex) {
            loading = false;
            showError(ex);
        }
    }

    private void saveFile(boolean choosePath) {
        Path destination = currentFile;
        if (destination == null || choosePath) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            destination = chooser.getSelectedFile().toPath();
            if (Files.exists(destination)) {
                int choice = JOptionPane.showConfirmDialog(frame,
                        "Replace the selected file?", "Confirm overwrite",
                        JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                if (choice != JOptionPane.YES_OPTION) return;
            }
        }
        try {
            Files.writeString(destination, editor.getText(), StandardCharsets.UTF_8);
            currentFile = destination;
            modified = false;
            updateTitle();
        } catch (IOException ex) {
            showError(ex);
        }
    }

    private void exitEditor() {
        if (confirmDiscard()) frame.dispose();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(frame, ex.getMessage(), "File error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MiniTextEditor::new);
    }
}
