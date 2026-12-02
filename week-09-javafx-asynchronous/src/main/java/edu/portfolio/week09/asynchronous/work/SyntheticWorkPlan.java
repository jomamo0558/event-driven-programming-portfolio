package edu.portfolio.week09.asynchronous.work;

/** Timing/progress parameters for the lab's synthetic workloads; contains no external data. */
public record SyntheticWorkPlan(int steps, long delayMillisPerStep) {
    public SyntheticWorkPlan {
        if (steps < 1) throw new IllegalArgumentException("steps must be positive");
        if (delayMillisPerStep < 0) throw new IllegalArgumentException("delay cannot be negative");
    }
    public long estimatedDurationMillis() { return Math.multiplyExact((long) steps, delayMillisPerStep); }
    public double fractionComplete(int completedSteps) {
        if (completedSteps < 0 || completedSteps > steps) throw new IllegalArgumentException("completed steps out of range");
        return (double) completedSteps / steps;
    }
}
