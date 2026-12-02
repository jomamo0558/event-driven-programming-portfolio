package edu.portfolio.week09.asynchronous.work;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SyntheticWorkPlanTest {
    @Test void estimatesDurationAndNormalizedProgress() {
        var plan = new SyntheticWorkPlan(40, 75);
        assertEquals(3000, plan.estimatedDurationMillis());
        assertEquals(0.0, plan.fractionComplete(0));
        assertEquals(0.5, plan.fractionComplete(20));
        assertEquals(1.0, plan.fractionComplete(40));
    }
    @Test void rejectsInvalidPlansAndProgress() {
        assertThrows(IllegalArgumentException.class, () -> new SyntheticWorkPlan(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new SyntheticWorkPlan(1, -1));
        var plan = new SyntheticWorkPlan(5, 0);
        assertThrows(IllegalArgumentException.class, () -> plan.fractionComplete(-1));
        assertThrows(IllegalArgumentException.class, () -> plan.fractionComplete(6));
    }
}
