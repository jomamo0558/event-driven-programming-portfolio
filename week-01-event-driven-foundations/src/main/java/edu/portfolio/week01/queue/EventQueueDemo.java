package edu.portfolio.week01.queue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/** A tiny single-threaded FIFO dispatch model for teaching; not Swing's implementation. */
public final class EventQueueDemo {
    public record UiEvent(String name) {
        public UiEvent { if (name == null || name.isBlank()) throw new IllegalArgumentException("event name is required"); }
    }
    private final Deque<UiEvent> queue = new ArrayDeque<>();
    public void post(UiEvent event) { queue.addLast(Objects.requireNonNull(event)); }
    public int pendingCount() { return queue.size(); }

    /** Processes at most one event, allowing a caller to observe enqueue/dequeue order. */
    public boolean dispatchOne(Consumer<UiEvent> handler) {
        Objects.requireNonNull(handler);
        UiEvent next = queue.pollFirst();
        if (next == null) return false;
        handler.accept(next);
        return true;
    }
    public List<String> drainNames() {
        List<String> handled = new ArrayList<>();
        while (dispatchOne(event -> handled.add(event.name()))) { /* one queued event per turn */ }
        return List.copyOf(handled);
    }

    public static void main(String[] args) {
        EventQueueDemo loop = new EventQueueDemo();
        loop.post(new UiEvent("Button A clicked"));
        loop.post(new UiEvent("Timer fired"));
        loop.post(new UiEvent("Text field updated"));
        System.out.println("Posted events (FIFO): " + loop.drainNames());
        System.out.println("A slow handler delays every event behind it; keep UI handlers short.");
    }
}
