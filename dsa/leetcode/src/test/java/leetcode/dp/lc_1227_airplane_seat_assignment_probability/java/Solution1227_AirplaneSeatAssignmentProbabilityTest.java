package leetcode.dp.lc_1227_airplane_seat_assignment_probability.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1227_AirplaneSeatAssignmentProbability}.
 * Problem: Airplane Seat Assignment Probability - https://leetcode.com/problems/airplane-seat-assignment-probability/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1227_AirplaneSeatAssignmentProbabilityTest {

    private final Solution1227_AirplaneSeatAssignmentProbability solution = new Solution1227_AirplaneSeatAssignmentProbability();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 1.00000
        int n = 1;
        double expected = 1.0;

        double actual = solution.nthPersonGetsNthSeat(n);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 0.50000
        int n = 2;
        double expected = 0.5;

        double actual = solution.nthPersonGetsNthSeat(n);

        assertEquals(expected, actual, 1e-5);
    }
}
