package edu.portfolio.week07.events.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerPositionTest {
    @Test void movesByStepInRequestedDirection() {
        PlayerPosition start = new PlayerPosition(50, 60);
        assertEquals(new PlayerPosition(50, 45), start.move(PlayerPosition.Direction.UP, 15, 0, 0, 100, 100));
        assertEquals(new PlayerPosition(65, 60), start.move(PlayerPosition.Direction.RIGHT, 15, 0, 0, 100, 100));
    }

    @Test void clampsMovementAtEveryBoardBoundary() {
        assertEquals(new PlayerPosition(0, 100), new PlayerPosition(4, 96)
                .move(PlayerPosition.Direction.LEFT, 20, 0, 0, 100, 100)
                .move(PlayerPosition.Direction.DOWN, 20, 0, 0, 100, 100));
        assertEquals(new PlayerPosition(100, 0), new PlayerPosition(96, 4)
                .move(PlayerPosition.Direction.RIGHT, 20, 0, 0, 100, 100)
                .move(PlayerPosition.Direction.UP, 20, 0, 0, 100, 100));
    }

    @Test void rejectsInvalidMovementInputs() {
        PlayerPosition origin = new PlayerPosition(0, 0);
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> origin.move(null, 1, 0, 0, 10, 10)),
                () -> assertThrows(IllegalArgumentException.class, () -> origin.move(PlayerPosition.Direction.UP, -1, 0, 0, 10, 10)),
                () -> assertThrows(IllegalArgumentException.class, () -> new PlayerPosition(Double.NaN, 0)));
    }
}
