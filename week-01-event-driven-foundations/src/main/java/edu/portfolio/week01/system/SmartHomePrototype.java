package edu.portfolio.week01.system;

import javax.swing.*;
import java.awt.*;

/** A small event-driven Smart Home prototype with independent device controls. */
public final class SmartHomePrototype {
    private final JLabel summary = new JLabel("All devices are off");
    private final JTextArea log = new JTextArea(8, 32);
    private boolean lights;
    private boolean alarm;
    private int temperature = 20;

    private SmartHomePrototype() {
        JFrame frame = new JFrame("Week 1 - Smart Home Prototype");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));

        JPanel controls = new JPanel(new GridLayout(0, 2, 8, 8));
        JButton lightButton = new JButton("Toggle lights");
        JButton alarmButton = new JButton("Toggle alarm");
        JButton warmer = new JButton("Increase temperature");
        JButton cooler = new JButton("Decrease temperature");
        lightButton.addActionListener(e -> { lights = !lights; record("Lights " + state(lights)); });
        alarmButton.addActionListener(e -> { alarm = !alarm; record("Alarm " + state(alarm)); });
        warmer.addActionListener(e -> { temperature = Math.min(30, temperature + 1); record("Thermostat set to " + temperature + " C"); });
        cooler.addActionListener(e -> { temperature = Math.max(15, temperature - 1); record("Thermostat set to " + temperature + " C"); });
        controls.add(lightButton); controls.add(alarmButton);
        controls.add(warmer); controls.add(cooler);

        log.setEditable(false);
        frame.add(summary, BorderLayout.NORTH);
        frame.add(controls, BorderLayout.CENTER);
        frame.add(new JScrollPane(log), BorderLayout.SOUTH);
        frame.setSize(480, 360);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String state(boolean on) { return on ? "on" : "off"; }

    private void record(String message) {
        log.append(message + System.lineSeparator());
        summary.setText("Lights: " + state(lights) + " | Alarm: " + state(alarm)
                + " | Thermostat: " + temperature + " C");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SmartHomePrototype::new);
    }
}
