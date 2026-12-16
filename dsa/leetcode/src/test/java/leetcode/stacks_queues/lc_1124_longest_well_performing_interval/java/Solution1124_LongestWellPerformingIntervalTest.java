package leetcode.stacks_queues.lc_1124_longest_well_performing_interval.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1124_LongestWellPerformingInterval}.
 * Problem: Longest Well-Performing Interval - https://leetcode.com/problems/longest-well-performing-interval/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1124_LongestWellPerformingIntervalTest {

    private final Solution1124_LongestWellPerformingInterval solution = new Solution1124_LongestWellPerformingInterval();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hours = [9,9,6,0,6,6,9]
        // Output: 3
        int[] hours = new int[]{9, 9, 6, 0, 6, 6, 9};
        int expected = 3;

        int actual = solution.longestWPI(hours);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hours = [6,6,6]
        // Output: 0
        int[] hours = new int[]{6, 6, 6};
        int expected = 0;

        int actual = solution.longestWPI(hours);

        assertEquals(expected, actual);
    }
}
