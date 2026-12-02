package edu.portfolio.week08.bindings.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** Small observable model: expose properties for observation/binding and bean-style accessors for callers. */
public final class Person {
    private final StringProperty name = new SimpleStringProperty(this, "name", "");
    private final IntegerProperty age = new SimpleIntegerProperty(this, "age", 0);

    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value == null ? "" : value); }
    public StringProperty nameProperty() { return name; }
    public int getAge() { return age.get(); }
    public void setAge(int value) {
        if (value < 0) throw new IllegalArgumentException("Age cannot be negative");
        age.set(value);
    }
    public IntegerProperty ageProperty() { return age; }
}
