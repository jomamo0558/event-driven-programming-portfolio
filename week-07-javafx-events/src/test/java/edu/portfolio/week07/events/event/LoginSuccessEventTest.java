package edu.portfolio.week07.events.event;

import javafx.event.Event;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginSuccessEventTest {
    @Test void carriesTrimmedNameAndTypedEventType() {
        LoginSuccessEvent event = new LoginSuccessEvent("  Learner  ");
        assertEquals("Learner", event.getUsername());
        assertEquals(LoginSuccessEvent.LOGIN_SUCCESS, event.getEventType());
        assertEquals(Event.ANY, LoginSuccessEvent.LOGIN_SUCCESS.getSuperType());
    }

    @Test void rejectsMissingOrBlankName() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new LoginSuccessEvent(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new LoginSuccessEvent("  ")));
    }
}
