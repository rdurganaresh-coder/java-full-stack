package leetcode.binary_search.lc_1870_minimum_speed_to_arrive_on_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1870_MinimumSpeedToArriveOnTime}.
 * Problem: Minimum Speed to Arrive on Time - https://leetcode.com/problems/minimum-speed-to-arrive-on-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1870_MinimumSpeedToArriveOnTimeTest {

    private final Solution1870_MinimumSpeedToArriveOnTime solution = new Solution1870_MinimumSpeedToArriveOnTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dist = [1,3,2], hour = 6
        // Output: 1
        int[] dist = new int[]{1, 3, 2};
        double hour = 6.0;
        int expected = 1;

        int actual = solution.minSpeedOnTime(dist, hour);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dist = [1,3,2], hour = 2.7
        // Output: 3
        int[] dist = new int[]{1, 3, 2};
        double hour = 2.7;
        int expected = 3;

        int actual = solution.minSpeedOnTime(dist, hour);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  dist = [1,3,2], hour = 1.9
        // Output: -1
        int[] dist = new int[]{1, 3, 2};
        double hour = 1.9;
        int expected = -1;

        int actual = solution.minSpeedOnTime(dist, hour);

        assertEquals(expected, actual);
    }
}
