package edu.portfolio.week03.swing;

import javax.swing.*;
import java.awt.*;

/** Contrasts an intentionally blocking EDT handler with a SwingWorker repair. */
public final class EdtResponsivenessDemo {
    private EdtResponsivenessDemo() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 3 - EDT Responsiveness");
            frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            frame.setLayout(new BorderLayout(8, 8));

            JLabel status = new JLabel("Try each button, then try moving the window.");
            JButton blocking = new JButton("Run 3-second task on EDT (bad)");
            JButton background = new JButton("Run 3-second task in SwingWorker (good)");
            JProgressBar progress = new JProgressBar();
            progress.setIndeterminate(false);

            blocking.addActionListener(event -> {
                status.setText("EDT is blocked for three seconds...");
                progress.setIndeterminate(true);
                try {
                    Thread.sleep(3_000); // Intentionally bad: freezes event dispatch and repaint.
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } finally {
                    progress.setIndeterminate(false);
                }
                status.setText("Blocking handler finished; queued UI events can now run.");
            });

            background.addActionListener(event -> {
                blocking.setEnabled(false);
                background.setEnabled(false);
                progress.setIndeterminate(true);
                status.setText("Working in background; the window should remain responsive.");
                new SwingWorker<Void, Void>() {
                    @Override protected Void doInBackground() throws InterruptedException {
                        Thread.sleep(3_000);
                        return null;
                    }
                    @Override protected void done() {
                        progress.setIndeterminate(false);
                        status.setText("Background task finished; UI update returned to the EDT.");
                        blocking.setEnabled(true);
                        background.setEnabled(true);
                    }
                }.execute();
            });

            JPanel actions = new JPanel(new FlowLayout());
            actions.add(blocking);
            actions.add(background);
            frame.add(actions, BorderLayout.CENTER);
            frame.add(status, BorderLayout.NORTH);
            frame.add(progress, BorderLayout.SOUTH);
            frame.setSize(650, 180);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
