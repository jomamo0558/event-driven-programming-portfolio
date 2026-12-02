package edu.portfolio.week02.comparison;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/** Standard-library JavaBeans push notifications with old/new values. */
public final class PropertyChangeDemo {
    private static final class Person {
        private final PropertyChangeSupport changes = new PropertyChangeSupport(this);
        private String name;
        void addListener(PropertyChangeListener listener) { changes.addPropertyChangeListener("name", listener); }
        void removeListener(PropertyChangeListener listener) { changes.removePropertyChangeListener("name", listener); }
        void setName(String newName) { String old = name; name = newName; changes.firePropertyChange("name", old, newName); }
    }
    private PropertyChangeDemo() {}
    public static void main(String[] args) {
        Person person = new Person();
        person.addListener(e -> System.out.println("Change: " + e.getOldValue() + " -> " + e.getNewValue()));
        person.addListener(e -> System.out.println("Listener noticed name " + e.getNewValue()));
        person.setName("Avery"); person.setName("Morgan");
    }
}
