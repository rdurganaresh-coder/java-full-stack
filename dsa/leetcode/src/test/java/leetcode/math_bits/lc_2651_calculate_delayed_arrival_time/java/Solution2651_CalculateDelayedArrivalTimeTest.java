package leetcode.math_bits.lc_2651_calculate_delayed_arrival_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2651_CalculateDelayedArrivalTime}.
 * Problem: Calculate Delayed Arrival Time - https://leetcode.com/problems/calculate-delayed-arrival-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2651_CalculateDelayedArrivalTimeTest {

    private final Solution2651_CalculateDelayedArrivalTime solution = new Solution2651_CalculateDelayedArrivalTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arrivalTime = 15, delayedTime = 5
        // Output: 20
        int arrivalTime = 15;
        int delayedTime = 5;
        int expected = 20;

        int actual = solution.findDelayedArrivalTime(arrivalTime, delayedTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arrivalTime = 13, delayedTime = 11
        // Output: 0
        int arrivalTime = 13;
        int delayedTime = 11;
        int expected = 0;

        int actual = solution.findDelayedArrivalTime(arrivalTime, delayedTime);

        assertEquals(expected, actual);
    }
}
