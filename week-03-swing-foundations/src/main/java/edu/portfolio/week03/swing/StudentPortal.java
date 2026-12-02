package edu.portfolio.week03.swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** A static Swing dashboard mockup; controls are intentionally not wired to behavior. */
public final class StudentPortal {
    private static final Color NAVY = new Color(24, 48, 86);
    private static final Color INK = new Color(34, 48, 68);
    private static final Color MUTED = new Color(105, 119, 138);
    private static final Color CANVAS = new Color(246, 248, 251);

    private StudentPortal() { }

    /** Safely queues all Swing construction and display on the Event Dispatch Thread. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentPortal::createAndShow);
    }

    private static void createAndShow() {
        if (!SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException("Swing window must be built on the EDT");
        }
        JFrame frame = new JFrame("Northstar University | Student Portal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(createDashboard());
        frame.setMinimumSize(new Dimension(820, 580));
        frame.setSize(1040, 700);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        System.out.println("Student Portal constructed on EDT: " + SwingUtilities.isEventDispatchThread());
    }

    /** Package-visible so the headless check can build and inspect the UI without a JFrame. */
    static JPanel createDashboard() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(CANVAS);
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createSidebar(), BorderLayout.WEST);
        root.add(createMainContent(), BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);
        return root;
    }

    private static JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(16, 0));
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        JLabel brand = new JLabel("NORTHSTAR   /   STUDENT PORTAL");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
        JLabel term = new JLabel("2026–27  •  SEMESTER 1");
        term.setForeground(new Color(202, 216, 237));
        term.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));
        JButton logout = quietButton("Sign out");
        header.add(brand, BorderLayout.WEST);
        header.add(term, BorderLayout.CENTER);
        header.add(logout, BorderLayout.EAST);
        return header;
    }

    private static JPanel createSidebar() {
        String[] items = {"Overview", "My courses", "Grades", "Fees & billing", "Timetable", "Messages"};
        JPanel nav = new JPanel(new GridLayout(items.length, 1, 0, 7));
        nav.setBackground(new Color(239, 243, 248));
        nav.setBorder(BorderFactory.createEmptyBorder(22, 14, 22, 14));
        nav.setPreferredSize(new Dimension(188, 0));
        for (int i = 0; i < items.length; i++) {
            JButton button = quietButton((i == 0 ? "●  " : "   ") + items[i]);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setForeground(i == 0 ? new Color(35, 91, 164) : INK);
            button.setBackground(i == 0 ? new Color(222, 234, 250) : Color.WHITE);
            nav.add(button);
        }
        return nav;
    }

    private static JPanel createMainContent() {
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(CANVAS);
        content.setBorder(BorderFactory.createEmptyBorder(28, 32, 24, 32));

        JLabel eyebrow = label("STUDENT OVERVIEW", 11, Font.BOLD, MUTED);
        JLabel welcome = label("Welcome back, Jordan", 25, Font.BOLD, INK);
        JLabel subline = label("Here is your academic snapshot for this semester.", 14, Font.PLAIN, MUTED);
        content.add(eyebrow);
        content.add(Box.createVerticalStrut(7));
        content.add(welcome);
        content.add(Box.createVerticalStrut(5));
        content.add(subline);
        content.add(Box.createVerticalStrut(24));

        JPanel cards = new JPanel(new GridLayout(1, 3, 14, 0));
        cards.setOpaque(false);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        cards.add(statCard("CURRENT GPA", "3.78", "+0.12 this term", new Color(40, 121, 99)));
        cards.add(statCard("CREDITS EARNED", "48 / 120", "12 in progress", new Color(48, 103, 171)));
        cards.add(statCard("TUITION BALANCE", "$0.00", "Account up to date", new Color(183, 116, 38)));
        content.add(cards);
        content.add(Box.createVerticalStrut(26));

        JLabel section = label("Recent updates", 18, Font.BOLD, INK);
        content.add(section);
        content.add(Box.createVerticalStrut(10));
        String[] updates = {
            "Course registration window opens Monday, 12 January.",
            "Your Intro to Data Systems assignment is due 18 December.",
            "Final examination timetable is now available.",
            "Library: one item due for return on 15 December."
        };
        for (int i = 0; i < updates.length; i++) {
            content.add(updateRow(String.format("%02d", i + 1), updates[i]));
            if (i < updates.length - 1) content.add(Box.createVerticalStrut(7));
        }
        content.add(Box.createVerticalGlue());
        return content;
    }

    private static JPanel statCard(String heading, String value, String detail, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createEmptyBorder(14, 15, 13, 14)));
        JLabel title = label(heading, 10, Font.BOLD, MUTED);
        JLabel number = label(value, 23, Font.BOLD, INK);
        JLabel note = label(detail, 11, Font.PLAIN, accent);
        JPanel values = new JPanel();
        values.setOpaque(false);
        values.setLayout(new BoxLayout(values, BoxLayout.Y_AXIS));
        values.add(number);
        values.add(Box.createVerticalStrut(3));
        values.add(note);
        card.add(title, BorderLayout.NORTH);
        card.add(values, BorderLayout.CENTER);
        return card;
    }

    private static JPanel updateRow(String index, String message) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 234, 241)),
                BorderFactory.createEmptyBorder(11, 13, 11, 13)));
        JLabel marker = label(index, 11, Font.BOLD, new Color(48, 103, 171));
        JLabel text = label(message, 13, Font.PLAIN, INK);
        row.add(marker, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        return row;
    }

    private static JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(225, 231, 239)),
                BorderFactory.createEmptyBorder(9, 18, 9, 18)));
        footer.add(label("PORTAL STATUS: SIGNED IN", 10, Font.BOLD, MUTED), BorderLayout.WEST);
        footer.add(label("Demo data • Last refreshed today", 10, Font.PLAIN, MUTED), BorderLayout.EAST);
        return footer;
    }

    private static JLabel label(String text, int size, int style, Color color) {
        JLabel result = new JLabel(text);
        result.setFont(new Font(Font.SANS_SERIF, style, size));
        result.setForeground(color);
        return result;
    }

    private static JButton quietButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 227, 237)),
                BorderFactory.createEmptyBorder(8, 11, 8, 11)));
        // Deliberately no action listener: this is a static Week 3 mockup.
        return button;
    }
}
