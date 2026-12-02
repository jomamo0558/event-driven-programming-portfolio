package edu.portfolio.week01;

import edu.portfolio.week01.calculator.CalculatorMath;
import edu.portfolio.week01.queue.EventQueueDemo;
import java.util.ArrayList;
import java.util.List;

/** Run with -ea; deliberately uses only the JDK. */
public final class SmokeChecks {
    private SmokeChecks() { }
    public static void main(String[] args) {
        check(CalculatorMath.calculate(7, "+", 5) == 12, "addition");
        check(CalculatorMath.calculate(9, "/", 3) == 3, "division");
        check(CalculatorMath.calculate(-2, "*", 4) == -8, "negative multiplication");
        expect(ArithmeticException.class, () -> CalculatorMath.calculate(1, "/", 0));
        expect(IllegalArgumentException.class, () -> CalculatorMath.calculate(1, "%", 2));
        expect(IllegalArgumentException.class, () -> CalculatorMath.calculate(Double.NaN, "+", 1));
        EventQueueDemo queue = new EventQueueDemo();
        queue.post(new EventQueueDemo.UiEvent("one"));
        queue.post(new EventQueueDemo.UiEvent("two"));
        check(queue.pendingCount() == 2, "pending count");
        List<String> seen = new ArrayList<>();
        check(queue.dispatchOne(event -> seen.add(event.name())), "first dispatch succeeds");
        check(seen.equals(List.of("one")), "dispatches one event FIFO");
        check(queue.drainNames().equals(List.of("two")), "remaining FIFO drain");
        check(!queue.dispatchOne(event -> { }), "empty queue has no dispatch");
        System.out.println("All Week 1 smoke checks passed.");
    }
    private static void check(boolean condition, String label) {
        if (!condition) throw new AssertionError("Failed: " + label);
    }
    private static void expect(Class<? extends Throwable> type, Runnable action) {
        try { action.run(); }
        catch (Throwable ex) { if (type.isInstance(ex)) return; throw new AssertionError("Unexpected exception", ex); }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
