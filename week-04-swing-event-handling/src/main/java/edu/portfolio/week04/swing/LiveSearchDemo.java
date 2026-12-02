package edu.portfolio.week04.swing;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.List;

/** Filters a list immediately as text is entered, using a DocumentListener. */
public final class LiveSearchDemo {
    private static final List<String> ITEMS = List.of(
            "Computer Science", "Information Technology", "Software Engineering",
            "Data Science", "Cyber Security", "Business Information Systems",
            "Computer Engineering", "Applied Mathematics");

    private LiveSearchDemo() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 4 - Live Search");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(8, 8));

            JTextField search = new JTextField();
            DefaultListModel<String> model = new DefaultListModel<>();
            JList<String> results = new JList<>(model);
            Runnable filter = () -> {
                String query = search.getText().trim().toLowerCase();
                model.clear();
                ITEMS.stream().filter(item -> item.toLowerCase().contains(query))
                        .forEach(model::addElement);
            };
            search.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) { filter.run(); }
                public void removeUpdate(DocumentEvent e) { filter.run(); }
                public void changedUpdate(DocumentEvent e) { filter.run(); }
            });
            frame.add(new JLabel("Search courses:"), BorderLayout.NORTH);
            frame.add(search, BorderLayout.CENTER);
            frame.add(new JScrollPane(results), BorderLayout.SOUTH);
            filter.run();
            frame.setSize(380, 300);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
