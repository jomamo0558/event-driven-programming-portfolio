package edu.portfolio.week04.swing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.function.Consumer;

/** Focused runnable demonstrations of shared state listeners and ActionListener styles. */
public final class ItemListenerDemo {
    private ItemListenerDemo() { }

    /** One instance attached to multiple choices, making shared-listener reuse explicit. */
    public static final class SharedSelectionListener implements ItemListener {
        private final Consumer<ItemEvent> observer;
        public SharedSelectionListener(Consumer<ItemEvent> observer) { this.observer = observer; }
        @Override public void itemStateChanged(ItemEvent event) {
            if (event.getStateChange() == ItemEvent.SELECTED) observer.accept(event);
        }
    }

    private static final class NamedListener implements ActionListener {
        private final JLabel output;
        private NamedListener(JLabel output) { this.output = output; }
        @Override public void actionPerformed(ActionEvent event) { output.setText("Named class: " + event.getActionCommand()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("ActionListener techniques");
            frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            JPanel panel = new JPanel(new GridLayout(0, 1, 8, 8));
            panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
            JLabel output = new JLabel("Click a button to compare listener styles");
            JButton named = new JButton("Named class"); named.addActionListener(new NamedListener(output));
            JButton anonymous = new JButton("Anonymous class");
            anonymous.addActionListener(new ActionListener() {
                @Override public void actionPerformed(ActionEvent event) { output.setText("Anonymous class: " + event.getActionCommand()); }
            });
            JButton lambda = new JButton("Lambda");
            lambda.addActionListener(event -> output.setText("Lambda: " + event.getActionCommand()));
            JButton methodReference = new JButton("Method reference");
            methodReference.addActionListener(ItemListenerDemo::handleMethodReference);
            for (JButton button : new JButton[]{named, anonymous, lambda, methodReference}) panel.add(button);
            panel.add(output);
            frame.setContentPane(panel); frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }

    private static void handleMethodReference(ActionEvent event) {
        Component source = (Component) event.getSource();
        Window window = SwingUtilities.getWindowAncestor(source);
        if (window instanceof JFrame frame) {
            JLabel output = findLabel(frame.getContentPane());
            if (output != null) output.setText("Method reference: " + event.getActionCommand());
        }
    }

    private static JLabel findLabel(Container container) {
        for (Component component : container.getComponents()) {
            if (component instanceof JLabel label) return label;
            if (component instanceof Container nested) {
                JLabel found = findLabel(nested);
                if (found != null) return found;
            }
        }
        return null;
    }
}
