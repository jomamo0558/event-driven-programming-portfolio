package edu.portfolio.week10.university.model;

import javafx.beans.property.*;

/** Observable row model; JavaFX properties let TableView react to changes. */
public final class Student {
    private final IntegerProperty id = new SimpleIntegerProperty(this, "id");
    private final StringProperty registrationNumber = new SimpleStringProperty(this, "registrationNumber", "");
    private final StringProperty firstName = new SimpleStringProperty(this, "firstName", "");
    private final StringProperty lastName = new SimpleStringProperty(this, "lastName", "");
    private final StringProperty email = new SimpleStringProperty(this, "email", "");
    private final StringProperty programName = new SimpleStringProperty(this, "programName", "Unassigned");

    public Student(int id, String registrationNumber, String firstName, String lastName, String email, String programName) {
        this.id.set(id); this.registrationNumber.set(required(registrationNumber, "Registration number"));
        this.firstName.set(required(firstName, "First name")); this.lastName.set(required(lastName, "Last name"));
        this.email.set(required(email, "Email")); this.programName.set(programName == null ? "Unassigned" : programName);
    }
    private static String required(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " is required");
        return value.trim();
    }
    public IntegerProperty idProperty() { return id; }
    public StringProperty registrationNumberProperty() { return registrationNumber; }
    public StringProperty firstNameProperty() { return firstName; }
    public StringProperty lastNameProperty() { return lastName; }
    public StringProperty emailProperty() { return email; }
    public StringProperty programNameProperty() { return programName; }
    public int getId() { return id.get(); }
    public String getRegistrationNumber() { return registrationNumber.get(); }
    public String getFirstName() { return firstName.get(); }
    public String getLastName() { return lastName.get(); }
    public String getEmail() { return email.get(); }
    public String getProgramName() { return programName.get(); }
}
