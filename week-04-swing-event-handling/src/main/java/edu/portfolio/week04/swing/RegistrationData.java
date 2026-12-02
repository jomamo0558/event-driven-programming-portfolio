package edu.portfolio.week04.swing;

import java.util.List;
import java.util.regex.Pattern;

/** Validated submission summary. Passwords are intentionally never stored in this value object. */
public record RegistrationData(String name, String email, String role, List<String> interests,
                               String country, String comments) {
    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    public RegistrationData {
        interests = List.copyOf(interests);
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL.matcher(email.trim()).matches();
    }

    public static Validation validate(String name, String email, char[] password) {
        if (name == null || name.trim().isEmpty()) return new Validation(false, "Please enter your full name.");
        if (!isValidEmail(email)) return new Validation(false, "Please enter a valid email address.");
        if (password == null || password.length < 8) return new Validation(false, "Password must contain at least 8 characters.");
        return new Validation(true, "Registration details are valid.");
    }

    public String confirmationText() {
        return "Registration successful!\n\nName: " + name + "\nEmail: " + email + "\nRole: " + role
                + "\nInterests: " + (interests.isEmpty() ? "None" : String.join(", ", interests))
                + "\nCountry: " + country + "\nComments: " + (comments.isBlank() ? "None" : comments);
    }

    public record Validation(boolean valid, String message) { }
}
