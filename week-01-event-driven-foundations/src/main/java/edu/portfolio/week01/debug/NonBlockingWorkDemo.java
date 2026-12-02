package edu.portfolio.week01.debug;

import javax.swing.*;
import java.awt.*;

/** Illustrates the EDT fix: slow work is in doInBackground, Swing updates in done. */
public final class NonBlockingWorkDemo extends JFrame {
    private final JLabel status = new JLabel("Ready");
    private final JButton start = new JButton("Simulate 2-second task");

    public NonBlockingWorkDemo() {
        super("EDT debugging: keep handlers responsive");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        start.addActionListener(event -> {
            start.setEnabled(false);
            status.setText("Working in background — window remains responsive");
            new SwingWorker<String, Void>() {
                @Override protected String doInBackground() throws InterruptedException {
                    Thread.sleep(2_000); // deliberately slow stand-in; never sleep on the EDT
                    return "Finished";
                }
                @Override protected void done() {
                    try { status.setText(get()); }
                    catch (Exception ex) { status.setText("Task failed: " + ex.getMessage()); }
                    finally { start.setEnabled(true); }
                }
            }.execute();
        });
        add(status); add(start);
        setSize(460, 130); setLocationByPlatform(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NonBlockingWorkDemo().setVisible(true));
    }
}
