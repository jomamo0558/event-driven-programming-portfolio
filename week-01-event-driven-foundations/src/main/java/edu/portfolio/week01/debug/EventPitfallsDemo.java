package edu.portfolio.week01.debug;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Interactive comparison of a missing listener, a safe UI-thread update,
 * and explicit listener registration/removal.
 */
public final class EventPitfallsDemo {
    private final JLabel status = new JLabel("Choose a demonstration.");
    private final PropertyChangeSupport changes = new PropertyChangeSupport(this);
    private PropertyChangeListener observer;

    private EventPitfallsDemo() {
        JFrame frame = new JFrame("Week 1 - Common Event-Handling Pitfalls");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        JPanel buttons = new JPanel(new GridLayout(0, 1, 6, 6));

        JButton broken = new JButton("Button without a listener");
        JButton repaired = new JButton("Button with a listener");
        JButton background = new JButton("Update from background work");
        JButton threadCheck = new JButton("Check thread and marshal UI update");
        JButton attach = new JButton("Attach observer");
        JButton detach = new JButton("Detach observer");

        repaired.addActionListener(e -> status.setText("Listener ran: button click received."));
        threadCheck.addActionListener(e -> {
            status.setText("Checking update thread...");
            Thread worker = new Thread(() -> {
                boolean onEdt = SwingUtilities.isEventDispatchThread();
                SwingUtilities.invokeLater(() -> status.setText(
                        "Worker thread was not the EDT (" + onEdt + "); UI update safely marshalled to EDT."));
            }, "week1-thread-check");
            worker.setDaemon(true);
            worker.start();
        });
        background.addActionListener(e -> {
            status.setText("Background task started...");
            new SwingWorker<String, Void>() {
                protected String doInBackground() throws InterruptedException {
                    Thread.sleep(700);
                    return "Background work finished; UI updated safely on the EDT.";
                }
                protected void done() {
                    try { status.setText(get()); }
                    catch (Exception ex) { status.setText("Background task failed."); }
                }
            }.execute();
        });
        attach.addActionListener(e -> {
            if (observer == null) {
                observer = event -> status.setText("Observer received: " + event.getNewValue());
                changes.addPropertyChangeListener("message", observer);
                status.setText("Observer attached.");
            }
        });
        detach.addActionListener(e -> {
            if (observer != null) {
                changes.removePropertyChangeListener("message", observer);
                observer = null;
                status.setText("Observer detached; no longer retained by this publisher.");
            }
        });
        buttons.add(new JLabel("The first button intentionally has no ActionListener."));
        buttons.add(broken); buttons.add(repaired); buttons.add(background); buttons.add(threadCheck);
        buttons.add(attach); buttons.add(detach);
        JButton publish = new JButton("Publish message");
        publish.addActionListener(e -> changes.firePropertyChange("message", null, "hello"));
        buttons.add(publish);

        frame.add(buttons, BorderLayout.CENTER);
        frame.add(status, BorderLayout.SOUTH);
        frame.setSize(480, 360);
        frame.setLocationRelativeTo(null);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override public void windowClosed(java.awt.event.WindowEvent e) {
                if (observer != null) changes.removePropertyChangeListener("message", observer);
            }
        });
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EventPitfallsDemo::new);
    }
}
