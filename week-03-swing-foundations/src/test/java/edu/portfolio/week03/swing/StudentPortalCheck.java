package edu.portfolio.week03.swing;

import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** Dependency-free smoke check; runs in headless environments. */
public final class StudentPortalCheck {
    private StudentPortalCheck() { }

    public static void main(String[] args) throws Exception {
        final JPanel[] root = new JPanel[1];
        SwingUtilities.invokeAndWait(() -> {
            require(SwingUtilities.isEventDispatchThread(), "test setup is on the EDT");
            root[0] = StudentPortal.createDashboard();
        });
        require(root[0] != null, "dashboard was constructed");
        List<Component> all = descendants(root[0]);
        List<JButton> buttons = ofType(all, JButton.class);
        List<JLabel> labels = ofType(all, JLabel.class);
        require(buttons.size() == 7, "six navigation buttons and one sign-out button; found " + buttons.size());
        require(labels.stream().anyMatch(label -> label.getText().contains("Welcome back")), "welcome heading exists");
        require(labels.stream().anyMatch(label -> label.getText().equals("3.78")), "GPA stat exists");
        require(labels.stream().anyMatch(label -> label.getText().equals("48 / 120")), "credits stat exists");
        require(labels.stream().anyMatch(label -> label.getText().equals("$0.00")), "tuition stat exists");
        require(labels.stream().anyMatch(label -> label.getText().contains("registration window")), "notification list exists");
        require(labels.stream().anyMatch(label -> label.getText().contains("PORTAL STATUS")), "status footer exists");
        require(buttons.stream().allMatch(button -> button.getActionListeners().length == 0), "mockup buttons have no actions");
        require(hasGridWithSix(root[0]), "sidebar uses a six-row GridLayout");
        System.out.println("PASS: dashboard constructs on EDT; required content/layout exists; controls remain static.");
    }

    private static boolean hasGridWithSix(Container container) {
        if (container.getLayout() instanceof GridLayout grid && grid.getRows() == 6) return true;
        for (Component child : container.getComponents()) {
            if (child instanceof Container nested && hasGridWithSix(nested)) return true;
        }
        return false;
    }

    private static List<Component> descendants(Container root) {
        List<Component> result = new ArrayList<>();
        collect(root, result);
        return result;
    }

    private static void collect(Container parent, List<Component> result) {
        for (Component child : parent.getComponents()) {
            result.add(child);
            if (child instanceof Container nested) collect(nested, result);
        }
    }

    private static <T> List<T> ofType(List<Component> items, Class<T> type) {
        return items.stream().filter(type::isInstance).map(type::cast).toList();
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
