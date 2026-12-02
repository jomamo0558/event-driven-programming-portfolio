package edu.portfolio.week10.university.service;

import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;

/** Bounded FIFO hand-off between a producer and consumer thread. */
public final class BoundedEventQueue {
    private final ArrayBlockingQueue<String> queue;

    public BoundedEventQueue(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Capacity must be positive");
        queue = new ArrayBlockingQueue<>(capacity);
    }

    /** Waits for capacity when the queue is full, providing producer backpressure. */
    public void publish(String event) throws InterruptedException {
        queue.put(Objects.requireNonNull(event, "event"));
    }

    /** Waits until an event is available and returns the oldest queued event. */
    public String consume() throws InterruptedException {
        return queue.take();
    }

    public int size() { return queue.size(); }
    public int capacity() { return queue.size() + queue.remainingCapacity(); }
    public int remainingCapacity() { return queue.remainingCapacity(); }
}
