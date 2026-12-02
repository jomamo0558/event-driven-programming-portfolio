package edu.portfolio.week08.bindings.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistrationFormModelTest {
    @Test void computedValuesAndValidityReactToPropertyChanges() {
        RegistrationFormModel form = new RegistrationFormModel();
        assertFalse(form.validBinding().get());
        form.nameProperty().set("Sam"); form.emailProperty().set("sam@example.test");
        form.bioProperty().set("Hello");
        assertTrue(form.validBinding().get());
        assertEquals("5 / 150 characters", form.characterCountBinding().get());
        assertEquals("Hi, I am Sam. Hello", form.previewBinding().get());
        form.bioProperty().set("x".repeat(151)); assertFalse(form.validBinding().get());
        assertEquals("151 / 150 characters", form.characterCountBinding().get());
    }
    @Test void rejectsBlankNameMalformedEmailAndAcceptsBoundaryLength() {
        RegistrationFormModel form = new RegistrationFormModel();
        form.nameProperty().set("  "); form.emailProperty().set("x@example.test"); assertFalse(form.validBinding().get());
        form.nameProperty().set("Lee"); form.emailProperty().set("not-an-email"); assertFalse(form.validBinding().get());
        form.emailProperty().set("lee@example.test"); form.bioProperty().set("x".repeat(150)); assertTrue(form.validBinding().get());
    }
}
