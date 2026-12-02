package edu.portfolio.week08.bindings.model;

import javafx.beans.InvalidationListener;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {
    @Test void exposesObservablePropertiesAndBeanAccessors() {
        Person person = new Person(); person.setName("Ari"); person.setAge(19);
        assertEquals("Ari", person.getName()); assertEquals(19, person.getAge());
        assertEquals("name", person.nameProperty().getName());
    }
    @Test void changeAndInvalidationListenersReportDistinctInformation() {
        Person person = new Person(); List<String> changed = new ArrayList<>(); int[] invalidations = {0};
        person.nameProperty().addListener((observable, oldValue, newValue) -> changed.add(oldValue + "→" + newValue));
        person.nameProperty().addListener((InvalidationListener) observable -> invalidations[0]++);
        person.setName("Ada"); person.setName("Ada"); person.setName("Lin");
        assertEquals(List.of("→Ada", "Ada→Lin"), changed);
        assertEquals(2, invalidations[0]);
    }
    @Test void rejectsNegativeAgeAndNormalizesNullName() {
        Person person = new Person(); person.setName(null); assertEquals("", person.getName());
        assertThrows(IllegalArgumentException.class, () -> person.setAge(-1));
    }
}
