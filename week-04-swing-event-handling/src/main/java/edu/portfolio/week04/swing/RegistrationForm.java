package edu.portfolio.week04.swing;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/** Interactive registration example; construct and interact with it on the Swing EDT. */
public final class RegistrationForm extends JPanel {
    private final JTextField nameField = new JTextField(24);
    private final JTextField emailField = new JTextField(24);
    private final JPasswordField passwordField = new JPasswordField(24);
    private final JRadioButton studentRadio = new JRadioButton("Student");
    private final JRadioButton staffRadio = new JRadioButton("Staff");
    private final JRadioButton otherRadio = new JRadioButton("Other");
    private final JCheckBox programmingCheck = new JCheckBox("Programming");
    private final JCheckBox designCheck = new JCheckBox("Design");
    private final JCheckBox communityCheck = new JCheckBox("Community");
    private final JComboBox<String> countryBox = new JComboBox<>(new String[]{"Kenya", "Tanzania", "Uganda", "Rwanda"});
    private final JTextArea commentsArea = new JTextArea(3, 24);
    private final JLabel statusLabel = new JLabel("Status: Ready");
    private final JLabel liveValidationLabel = new JLabel("Enter a name and a valid email address.");
    private final JButton submitButton = new JButton("Submit");
    private final JButton clearButton = new JButton("Clear");
    private final JButton exitButton = new JButton("Exit");
    private final ButtonGroup roleGroup = new ButtonGroup();
    private RegistrationData lastSubmission;
    private JFrame owner;

    public RegistrationForm() {
        super(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(18, 22, 16, 22));
        setPreferredSize(new Dimension(570, 600));
        buildForm();
        bindListeners();
        updateLiveValidation();
    }

    private void buildForm() {
        JLabel title = new JLabel("Registration Form", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        add(title, BorderLayout.NORTH);
        JPanel fields = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.LINE_START;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0;
        int row = 0;
        addRow(fields, c, row++, "Full name", nameField);
        addRow(fields, c, row++, "Email", emailField);
        addRow(fields, c, row++, "Password (8+ characters)", passwordField);
        roleGroup.add(studentRadio); roleGroup.add(staffRadio); roleGroup.add(otherRadio);
        JPanel roles = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        roles.add(studentRadio); roles.add(staffRadio); roles.add(otherRadio);
        addRow(fields, c, row++, "Role", roles);
        JPanel interests = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        interests.add(programmingCheck); interests.add(designCheck); interests.add(communityCheck);
        addRow(fields, c, row++, "Interests", interests);
        addRow(fields, c, row++, "Country", countryBox);
        commentsArea.setLineWrap(true);
        commentsArea.setWrapStyleWord(true);
        addRow(fields, c, row++, "Comments", new JScrollPane(commentsArea));
        c.gridx = 1; c.gridy = row; c.weightx = 1;
        liveValidationLabel.setForeground(new Color(80, 80, 80));
        fields.add(liveValidationLabel, c);
        add(fields, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(6, 8));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.add(submitButton); actions.add(clearButton); actions.add(exitButton);
        bottom.add(actions, BorderLayout.NORTH);
        bottom.add(statusLabel, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
        submitButton.setToolTipText("Validate and submit the registration");
        clearButton.setToolTipText("Clear all fields and selections");
        exitButton.setToolTipText("Close the registration window");
    }

    private static void addRow(JPanel panel, GridBagConstraints c, int row, String label, Component component) {
        c.gridy = row; c.gridx = 0; c.weightx = 0;
        panel.add(new JLabel(label + ":"), c);
        c.gridx = 1; c.weightx = 1;
        panel.add(component, c);
    }

    private void bindListeners() {
        // A single named ItemListener instance is intentionally shared by all selectable options.
        ItemListenerDemo.SharedSelectionListener selectionListener = new ItemListenerDemo.SharedSelectionListener(
                event -> statusLabel.setText("Selection changed: " + event.getItem()));
        for (JCheckBox box : List.of(programmingCheck, designCheck, communityCheck)) box.addItemListener(selectionListener);
        for (JRadioButton radio : List.of(studentRadio, staffRadio, otherRadio)) radio.addItemListener(selectionListener);
        DocumentListener liveListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateLiveValidation(); }
            public void removeUpdate(DocumentEvent e) { updateLiveValidation(); }
            public void changedUpdate(DocumentEvent e) { updateLiveValidation(); }
        };
        nameField.getDocument().addDocumentListener(liveListener);
        emailField.getDocument().addDocumentListener(liveListener);

        // Named-class ActionListener: reusable validation/submission behavior.
        submitButton.addActionListener(new SubmitListener(this));
        // Anonymous ActionListener: a concise, local reset behavior.
        clearButton.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent event) { clearForm(); }
        });
        // Lambda ActionListener: use the existing close handler through a tiny expression.
        exitButton.addActionListener(event -> requestClose());
        // Method reference ActionListener: the same handler may also be reused elsewhere.
        nameField.addActionListener(this::submitFromKeyboard);
        emailField.addActionListener(this::submitFromKeyboard);
        bindShortcut("ESCAPE", "clear-form", clearButton::doClick);
    }

    private void bindShortcut(String keystroke, String actionName, Runnable action) {
        getInputMap(WHEN_ANCESTOR_OF_FOCUSED_COMPONENT).put(KeyStroke.getKeyStroke(keystroke), actionName);
        getActionMap().put(actionName, new AbstractAction() {
            @Override public void actionPerformed(ActionEvent event) { action.run(); }
        });
    }

    private void submitFromKeyboard(ActionEvent event) { submitButton.doClick(); }

    private void updateLiveValidation() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        boolean valid = !name.isEmpty() && RegistrationData.isValidEmail(email);
        liveValidationLabel.setText(valid ? "Name and email look valid; complete the remaining fields." : "Live check: name is required and email must be valid.");
        liveValidationLabel.setForeground(valid ? new Color(0, 115, 60) : new Color(150, 85, 0));
    }

    private void handleSubmit() {
        char[] password = passwordField.getPassword();
        RegistrationData.Validation validation = RegistrationData.validate(nameField.getText(), emailField.getText(), password);
        java.util.Arrays.fill(password, '\0');
        if (!validation.valid()) {
            lastSubmission = null;
            statusLabel.setForeground(new Color(170, 35, 35));
            statusLabel.setText("Error: " + validation.message());
            if (!GraphicsEnvironment.isHeadless()) JOptionPane.showMessageDialog(owner, validation.message(), "Check your registration", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String role = studentRadio.isSelected() ? "Student" : staffRadio.isSelected() ? "Staff" : otherRadio.isSelected() ? "Other" : "Not specified";
        List<String> interests = new ArrayList<>();
        if (programmingCheck.isSelected()) interests.add("Programming");
        if (designCheck.isSelected()) interests.add("Design");
        if (communityCheck.isSelected()) interests.add("Community");
        lastSubmission = new RegistrationData(nameField.getText().trim(), emailField.getText().trim(), role,
                interests, (String) countryBox.getSelectedItem(), commentsArea.getText().trim());
        statusLabel.setForeground(new Color(0, 115, 60));
        statusLabel.setText("Registration submitted successfully.");
        if (!GraphicsEnvironment.isHeadless()) JOptionPane.showMessageDialog(owner, lastSubmission.confirmationText(), "Registration complete", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() {
        nameField.setText(""); emailField.setText(""); passwordField.setText(""); roleGroup.clearSelection();
        programmingCheck.setSelected(false); designCheck.setSelected(false); communityCheck.setSelected(false);
        countryBox.setSelectedIndex(0); commentsArea.setText(""); lastSubmission = null;
        statusLabel.setForeground(Color.DARK_GRAY); statusLabel.setText("Status: Form cleared");
        nameField.requestFocusInWindow();
    }

    private void requestClose() {
        if (owner == null) return;
        if (GraphicsEnvironment.isHeadless() || JOptionPane.showConfirmDialog(owner, "Close the registration form?", "Confirm exit", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) owner.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RegistrationForm form = new RegistrationForm();
            JFrame frame = new JFrame("Week 4 — Swing Registration");
            form.owner = frame;
            frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            frame.setContentPane(form);
            frame.pack();
            frame.setMinimumSize(new Dimension(540, 560));
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    // Narrow, package-visible hooks let deterministic checks exercise real UI events headlessly.
    void setOwnerForTest(JFrame frame) { owner = frame; }
    JButton submitButtonForTest() { return submitButton; }
    JButton clearButtonForTest() { return clearButton; }
    JButton exitButtonForTest() { return exitButton; }
    JTextField nameFieldForTest() { return nameField; }
    JTextField emailFieldForTest() { return emailField; }
    JPasswordField passwordFieldForTest() { return passwordField; }
    JRadioButton studentRadioForTest() { return studentRadio; }
    JCheckBox programmingCheckForTest() { return programmingCheck; }
    JComboBox<String> countryBoxForTest() { return countryBox; }
    JTextArea commentsAreaForTest() { return commentsArea; }
    JLabel statusLabelForTest() { return statusLabel; }
    JLabel liveLabelForTest() { return liveValidationLabel; }
    RegistrationData lastSubmissionForTest() { return lastSubmission; }

    private static final class SubmitListener implements ActionListener {
        private final RegistrationForm form;
        private SubmitListener(RegistrationForm form) { this.form = form; }
        @Override public void actionPerformed(ActionEvent event) { form.handleSubmit(); }
    }
}
