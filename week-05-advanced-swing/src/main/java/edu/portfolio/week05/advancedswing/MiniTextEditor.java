package edu.portfolio.week05.advancedswing;

import javax.swing.*;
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

    private MiniTextEditor() {
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        editor.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        frame.add(new JScrollPane(editor), BorderLayout.CENTER);
        frame.setJMenuBar(createMenuBar());
        frame.setSize(720, 480);
        frame.setLocationRelativeTo(null);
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
        fresh.addActionListener(e -> { editor.setText(""); currentFile = null; });
        open.addActionListener(e -> openFile());
        save.addActionListener(e -> saveFile(false));
        saveAs.addActionListener(e -> saveFile(true));
        exit.addActionListener(e -> frame.dispose());
        file.add(fresh); file.add(open); file.add(save); file.add(saveAs);
        file.addSeparator(); file.add(exit);
        bar.add(file);
        return bar;
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
        currentFile = chooser.getSelectedFile().toPath();
        try {
            editor.setText(Files.readString(currentFile, StandardCharsets.UTF_8));
            frame.setTitle("Week 5 - " + currentFile.getFileName());
        } catch (IOException ex) {
            showError(ex);
        }
    }

    private void saveFile(boolean choosePath) {
        if (currentFile == null || choosePath) {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            currentFile = chooser.getSelectedFile().toPath();
        }
        try {
            Files.writeString(currentFile, editor.getText(), StandardCharsets.UTF_8);
            frame.setTitle("Week 5 - " + currentFile.getFileName());
        } catch (IOException ex) {
            showError(ex);
        }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(frame, ex.getMessage(), "File error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MiniTextEditor::new);
    }
}
