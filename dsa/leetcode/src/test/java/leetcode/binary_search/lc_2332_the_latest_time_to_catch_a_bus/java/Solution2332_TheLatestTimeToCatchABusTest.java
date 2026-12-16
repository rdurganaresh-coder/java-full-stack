package leetcode.binary_search.lc_2332_the_latest_time_to_catch_a_bus.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2332_TheLatestTimeToCatchABus}.
 * Problem: The Latest Time to Catch a Bus - https://leetcode.com/problems/the-latest-time-to-catch-a-bus/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2332_TheLatestTimeToCatchABusTest {

    private final Solution2332_TheLatestTimeToCatchABus solution = new Solution2332_TheLatestTimeToCatchABus();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  buses = [10,20], passengers = [2,17,18,19], capacity = 2
        // Output: 16
        int[] buses = new int[]{10, 20};
        int[] passengers = new int[]{2, 17, 18, 19};
        int capacity = 2;
        int expected = 16;

        int actual = solution.latestTimeCatchTheBus(buses, passengers, capacity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  buses = [20,30,10], passengers = [19,13,26,4,25,11,21], capacity = 2
        // Output: 20
        int[] buses = new int[]{20, 30, 10};
        int[] passengers = new int[]{19, 13, 26, 4, 25, 11, 21};
        int capacity = 2;
        int expected = 20;

        int actual = solution.latestTimeCatchTheBus(buses, passengers, capacity);

        assertEquals(expected, actual);
    }
}
