package edu.portfolio.week03.swing;

import javax.swing.*;
import java.awt.*;

/** Component gallery and layout-manager examples for the Swing foundations activities. */
public final class SwingFoundationsShowcase {
    private SwingFoundationsShowcase() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 3 - Swing Components and Layouts");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("Components", componentGallery());
            tabs.addTab("FlowLayout", flowExample());
            tabs.addTab("BorderLayout", borderExample());
            tabs.addTab("GridLayout", gridExample());
            tabs.addTab("Combined", combinedExample());
            frame.add(tabs);
            frame.setSize(620, 420);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static JPanel componentGallery() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("JLabel: display text"));
        panel.add(new JTextField("JTextField: enter text"));
        panel.add(new JButton("JButton"));
        panel.add(new JCheckBox("JCheckBox"));
        ButtonGroup group = new ButtonGroup();
        JRadioButton first = new JRadioButton("JRadioButton A", true);
        JRadioButton second = new JRadioButton("JRadioButton B");
        group.add(first); group.add(second);
        JPanel radios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radios.add(first); radios.add(second);
        panel.add(radios);
        panel.add(new JComboBox<>(new String[]{"JComboBox A", "JComboBox B"}));
        panel.add(new JSlider(0, 100, 40));
        panel.add(new JProgressBar(0, 100) {{ setValue(65); setStringPainted(true); }});
        return panel;
    }

    private static JPanel flowExample() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 20));
        panel.add(new JButton("First")); panel.add(new JButton("Second"));
        panel.add(new JButton("Third"));
        return panel;
    }

    private static JPanel borderExample() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.add(new JLabel("NORTH", SwingConstants.CENTER), BorderLayout.NORTH);
        panel.add(new JButton("WEST"), BorderLayout.WEST);
        panel.add(new JTextArea("CENTER area"), BorderLayout.CENTER);
        panel.add(new JButton("EAST"), BorderLayout.EAST);
        panel.add(new JLabel("SOUTH", SwingConstants.CENTER), BorderLayout.SOUTH);
        return panel;
    }

    private static JPanel gridExample() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 8, 8));
        for (int i = 1; i <= 6; i++) panel.add(new JButton("Cell " + i));
        return panel;
    }

    private static JPanel combinedExample() {
        JPanel shell = new JPanel(new BorderLayout(8, 8));
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.add(new JLabel("Combined layout: BorderLayout + FlowLayout + GridLayout"));
        JPanel cards = new JPanel(new GridLayout(1, 3, 8, 8));
        cards.add(new JButton("Dashboard")); cards.add(new JButton("Courses"));
        cards.add(new JButton("Profile"));
        shell.add(header, BorderLayout.NORTH);
        shell.add(cards, BorderLayout.CENTER);
        shell.add(new JLabel("Status footer", SwingConstants.CENTER), BorderLayout.SOUTH);
        return shell;
    }
}
