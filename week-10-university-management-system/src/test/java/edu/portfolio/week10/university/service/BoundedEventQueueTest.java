package edu.portfolio.week10.university.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoundedEventQueueTest {
    @Test void preservesFifoOrderAndEnforcesCapacity() throws InterruptedException {
        BoundedEventQueue queue = new BoundedEventQueue(2);
        assertEquals(2, queue.capacity());
        queue.publish("first");
        queue.publish("second");
        assertEquals(0, queue.remainingCapacity());
        assertEquals(2, queue.size());
        assertEquals("first", queue.consume());
        assertEquals(1, queue.remainingCapacity());
        assertEquals("second", queue.consume());
        assertEquals(0, queue.size());
    }

    @Test void rejectsInvalidCapacityAndNullEvents() {
        assertThrows(IllegalArgumentException.class, () -> new BoundedEventQueue(0));
        assertThrows(NullPointerException.class, () -> new BoundedEventQueue(1).publish(null));
    }
}
