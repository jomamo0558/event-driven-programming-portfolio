package edu.portfolio.week06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DemoFormValidatorTest {
    private final DemoFormValidator validator = new DemoFormValidator();

    @Test void rejectsNullAndBlankName() {
        assertEquals(DemoFormValidator.Result.MISSING_NAME, validator.validate(null, "note"));
        assertEquals(DemoFormValidator.Result.MISSING_NAME, validator.validate("  ", "note"));
    }

    @Test void rejectsMissingNoteAfterNameIsPresent() {
        assertEquals(DemoFormValidator.Result.MISSING_NOTE, validator.validate("Avery", " "));
    }

    @Test void acceptsBothNonBlankFields() {
        assertEquals(DemoFormValidator.Result.COMPLETE, validator.validate("Avery", "hello"));
    }
}
