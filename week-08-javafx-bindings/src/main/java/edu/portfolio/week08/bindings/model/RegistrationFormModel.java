package edu.portfolio.week08.bindings.model;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** Form state and derived values; UI code binds controls to these observable values. */
public final class RegistrationFormModel {
    public static final int MAX_BIO_LENGTH = 150;
    private final StringProperty name = new SimpleStringProperty(this, "name", "");
    private final StringProperty email = new SimpleStringProperty(this, "email", "");
    private final StringProperty bio = new SimpleStringProperty(this, "bio", "");
    private final StringBinding characterCount = Bindings.createStringBinding(
            () -> bio.get().length() + " / " + MAX_BIO_LENGTH + " characters", bio);
    private final StringBinding preview = Bindings.createStringBinding(
            () -> "Hi, I am " + name.get() + ". " + bio.get(), name, bio);
    private final BooleanBinding valid = Bindings.createBooleanBinding(
            () -> !name.get().isBlank() && email.get().contains("@")
                    && email.get().indexOf('@') > 0 && bio.get().length() <= MAX_BIO_LENGTH,
            name, email, bio);

    public StringProperty nameProperty() { return name; }
    public StringProperty emailProperty() { return email; }
    public StringProperty bioProperty() { return bio; }
    public StringBinding characterCountBinding() { return characterCount; }
    public StringBinding previewBinding() { return preview; }
    public BooleanBinding validBinding() { return valid; }
}
