package leetcode.dp.lc_0435_non_overlapping_intervals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0435_NonOverlappingIntervals}.
 * Problem: Non-overlapping Intervals - https://leetcode.com/problems/non-overlapping-intervals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0435_NonOverlappingIntervalsTest {

    private final Solution0435_NonOverlappingIntervals solution = new Solution0435_NonOverlappingIntervals();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,2],[2,3],[3,4],[1,3]]
        // Output: 1
        int[][] intervals = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        int expected = 1;

        int actual = solution.eraseOverlapIntervals(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,2],[1,2],[1,2]]
        // Output: 2
        int[][] intervals = new int[][]{{1, 2}, {1, 2}, {1, 2}};
        int expected = 2;

        int actual = solution.eraseOverlapIntervals(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  intervals = [[1,2],[2,3]]
        // Output: 0
        int[][] intervals = new int[][]{{1, 2}, {2, 3}};
        int expected = 0;

        int actual = solution.eraseOverlapIntervals(intervals);

        assertEquals(expected, actual);
    }
}
