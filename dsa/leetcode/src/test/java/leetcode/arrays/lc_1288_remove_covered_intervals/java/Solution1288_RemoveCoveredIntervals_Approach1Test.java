package leetcode.arrays.lc_1288_remove_covered_intervals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1288_RemoveCoveredIntervals_Approach1}.
 * Problem: Remove Covered Intervals - https://leetcode.com/problems/remove-covered-intervals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1288_RemoveCoveredIntervals_Approach1Test {

    private final Solution1288_RemoveCoveredIntervals_Approach1 solution = new Solution1288_RemoveCoveredIntervals_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,4],[3,6],[2,8]]
        // Output: 2
        int[][] intervals = new int[][]{{1, 4}, {3, 6}, {2, 8}};
        int expected = 2;

        int actual = solution.removeCoveredIntervals(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,4],[2,3]]
        // Output: 1
        int[][] intervals = new int[][]{{1, 4}, {2, 3}};
        int expected = 1;

        int actual = solution.removeCoveredIntervals(intervals);

        assertEquals(expected, actual);
    }
}
