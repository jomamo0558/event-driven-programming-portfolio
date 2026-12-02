package edu.portfolio.week04.swing;

import javax.swing.*;
import java.awt.*;

/** A small counter showing how button actions update application state. */
public final class CounterDemo {
    private int count;
    private final JLabel value = new JLabel("0", SwingConstants.CENTER);

    private CounterDemo() {
        JFrame frame = new JFrame("Week 4 - Counter");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(12, 12));
        value.setFont(value.getFont().deriveFont(Font.BOLD, 36f));
        frame.add(value, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout());
        JButton decrease = new JButton("−");
        JButton reset = new JButton("Reset");
        JButton increase = new JButton("+");
        decrease.addActionListener(event -> update(-1));
        reset.addActionListener(event -> { count = 0; render(); });
        increase.addActionListener(event -> update(1));
        actions.add(decrease);
        actions.add(reset);
        actions.add(increase);
        frame.add(actions, BorderLayout.SOUTH);
        frame.setSize(340, 220);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void update(int change) {
        count += change;
        render();
    }

    private void render() {
        value.setText(Integer.toString(count));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CounterDemo::new);
    }
}
