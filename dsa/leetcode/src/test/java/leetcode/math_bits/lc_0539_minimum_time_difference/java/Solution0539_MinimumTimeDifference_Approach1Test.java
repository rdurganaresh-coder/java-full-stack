package leetcode.math_bits.lc_0539_minimum_time_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0539_MinimumTimeDifference_Approach1}.
 * Problem: Minimum Time Difference - https://leetcode.com/problems/minimum-time-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0539_MinimumTimeDifference_Approach1Test {

    private final Solution0539_MinimumTimeDifference_Approach1 solution = new Solution0539_MinimumTimeDifference_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  timePoints = ["23:59","00:00"]
        // Output: 1
        List<String> timePoints = new ArrayList<>(List.of("23:59", "00:00"));
        int expected = 1;

        int actual = solution.findMinDifference(timePoints);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  timePoints = ["00:00","23:59","00:00"]
        // Output: 0
        List<String> timePoints = new ArrayList<>(List.of("00:00", "23:59", "00:00"));
        int expected = 0;

        int actual = solution.findMinDifference(timePoints);

        assertEquals(expected, actual);
    }
}
