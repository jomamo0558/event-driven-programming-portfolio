package edu.portfolio.week04.swing;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.List;
import java.util.Locale;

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
                String query = search.getText().trim().toLowerCase(Locale.ROOT);
                model.clear();
                ITEMS.stream()
                        .filter(item -> item.toLowerCase(Locale.ROOT).contains(query))
                        .forEach(model::addElement);
            };
            search.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) { filter.run(); }
                public void removeUpdate(DocumentEvent e) { filter.run(); }
                public void changedUpdate(DocumentEvent e) { filter.run(); }
            });

            JPanel searchPanel = new JPanel(new BorderLayout(6, 6));
            searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
            searchPanel.add(new JLabel("Search courses:"), BorderLayout.NORTH);
            searchPanel.add(search, BorderLayout.CENTER);
            frame.add(searchPanel, BorderLayout.NORTH);
            frame.add(new JScrollPane(results), BorderLayout.CENTER);
            filter.run();
            frame.setSize(420, 320);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
