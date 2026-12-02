package edu.portfolio.week01.calculator;

import javax.swing.*;
import java.awt.*;

/** Interactive calculator: each button is an event source with an ActionListener handler. */
public final class EventDrivenCalculator extends JFrame {
    private final JTextField display = new JTextField("0");
    private double storedValue;
    private String pendingOperator;
    private boolean replaceDisplay = true;

    public EventDrivenCalculator() {
        super("Week 1 — Event-driven calculator");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        display.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        add(display, BorderLayout.NORTH);
        JPanel keys = new JPanel(new GridLayout(4, 4, 6, 6));
        keys.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        String[][] labels = {{"7", "8", "9", "/"}, {"4", "5", "6", "*"},
                {"1", "2", "3", "-"}, {"0", "C", "=", "+"}};
        for (String[] row : labels) for (String label : row) {
            JButton key = new JButton(label);
            key.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
            key.addActionListener(event -> handleKey(label));
            keys.add(key);
        }
        add(keys, BorderLayout.CENTER);
        setMinimumSize(new Dimension(290, 340));
        pack();
        setLocationByPlatform(true);
    }

    private void handleKey(String key) {
        if (key.matches("\\d")) {
            if (replaceDisplay || display.getText().equals("Error")) display.setText(key);
            else if (display.getText().length() < 14) display.setText(display.getText() + key);
            replaceDisplay = false;
        } else if (key.equals("C")) {
            display.setText("0"); storedValue = 0; pendingOperator = null; replaceDisplay = true;
        } else if (key.equals("=")) {
            if (pendingOperator == null || display.getText().equals("Error")) return;
            try {
                double answer = CalculatorMath.calculate(storedValue, pendingOperator, Double.parseDouble(display.getText()));
                display.setText(format(answer));
                pendingOperator = null;
            } catch (ArithmeticException | IllegalArgumentException ex) {
                display.setText("Error"); pendingOperator = null;
            }
            replaceDisplay = true;
        } else {
            if (display.getText().equals("Error")) { display.setText("0"); }
            storedValue = Double.parseDouble(display.getText());
            pendingOperator = key;
            replaceDisplay = true;
        }
    }

    private static String format(double value) {
        return value == Math.rint(value) && Math.abs(value) < 1.0e15
                ? Long.toString((long) value) : Double.toString(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EventDrivenCalculator().setVisible(true));
    }
}
