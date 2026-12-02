package edu.portfolio.week07.events.event;

import javafx.event.Event;
import javafx.event.EventType;

/** Domain notification fired after a non-blank demo login name is submitted. */
public final class LoginSuccessEvent extends Event {
    public static final EventType<LoginSuccessEvent> LOGIN_SUCCESS =
            new EventType<>(Event.ANY, "LOGIN_SUCCESS");

    private final String username;

    public LoginSuccessEvent(String username) {
        super(LOGIN_SUCCESS);
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username must not be blank");
        }
        this.username = username.trim();
    }

    public String getUsername() { return username; }

    @Override
    public LoginSuccessEvent copyFor(Object newSource, javafx.event.EventTarget newTarget) {
        return (LoginSuccessEvent) super.copyFor(newSource, newTarget);
    }

    @Override
    public EventType<? extends LoginSuccessEvent> getEventType() {
        return (EventType<? extends LoginSuccessEvent>) super.getEventType();
    }
}
