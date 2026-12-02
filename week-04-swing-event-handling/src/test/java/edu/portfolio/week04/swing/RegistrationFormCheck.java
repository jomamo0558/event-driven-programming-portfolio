package edu.portfolio.week04.swing;

import javax.swing.SwingUtilities;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/** Dependency-free executable assertions; run with java -ea in headless mode. */
public final class RegistrationFormCheck {
    private RegistrationFormCheck() { }

    public static void main(String[] args) throws Exception {
        check(RegistrationData.validate("  ", "person@example.org", "long-pass".toCharArray()).message().contains("name"), "blank name rejected");
        check(!RegistrationData.isValidEmail("person@invalid"), "malformed email rejected");
        check(RegistrationData.validate("A. Learner", "a.learner@example.org", "short".toCharArray()).message().contains("8 characters"), "short password rejected");
        check(RegistrationData.validate("A. Learner", "a.learner@example.org", "password8".toCharArray()).valid(), "valid details accepted");
        RegistrationData value = new RegistrationData("A. Learner", "a@example.org", "Student", List.of("Design"), "Kenya", "");
        check(!value.confirmationText().contains("password"), "password is not part of confirmation data");

        AtomicReference<Throwable> failure = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> {
            try {
                RegistrationForm form = new RegistrationForm();
                form.submitButtonForTest().doClick();
                check(form.statusLabelForTest().getText().contains("full name"), "empty submission reports first validation error");
                form.nameFieldForTest().setText("Sample Learner");
                form.emailFieldForTest().setText("sample@example.org");
                check(form.liveLabelForTest().getText().startsWith("Name and email look valid"), "DocumentListener updates live validation");
                form.passwordFieldForTest().setText("samplepass");
                form.studentRadioForTest().setSelected(true);
                form.programmingCheckForTest().setSelected(true);
                form.commentsAreaForTest().setText("Synthetic example entry");
                form.submitButtonForTest().doClick();
                check(form.lastSubmissionForTest() != null, "valid form creates submission summary");
                check(form.lastSubmissionForTest().interests().contains("Programming"), "checkbox state gathered");
                check(form.lastSubmissionForTest().role().equals("Student"), "radio state gathered");
                check(form.statusLabelForTest().getText().contains("successfully"), "valid submission reports success");
                form.clearButtonForTest().doClick();
                check(form.nameFieldForTest().getText().isEmpty(), "clear resets text field");
                check(!form.studentRadioForTest().isSelected(), "clear resets radio group");
                check(!form.programmingCheckForTest().isSelected(), "clear resets checkboxes");
                check(form.lastSubmissionForTest() == null, "clear drops submission summary");
            } catch (Throwable throwable) { failure.set(throwable); }
        });
        if (failure.get() != null) throw new AssertionError("Swing form check failed", failure.get());
        System.out.println("Week 4 checks passed: model validation, live document events, submit, state gathering, and clear.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }
}
