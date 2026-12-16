package leetcode.arrays.lc_0056_merge_intervals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0056_MergeIntervals_Approach2}.
 * Problem: Merge Intervals - https://leetcode.com/problems/merge-intervals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0056_MergeIntervals_Approach2Test {

    private final Solution0056_MergeIntervals_Approach2 solution = new Solution0056_MergeIntervals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,3],[2,6],[8,10],[15,18]]
        // Output: [[1,6],[8,10],[15,18]]
        int[][] intervals = new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] expected = new int[][]{{1, 6}, {8, 10}, {15, 18}};

        int[][] actual = solution.merge(intervals);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,4],[4,5]]
        // Output: [[1,5]]
        int[][] intervals = new int[][]{{1, 4}, {4, 5}};
        int[][] expected = new int[][]{{1, 5}};

        int[][] actual = solution.merge(intervals);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  intervals = [[4,7],[1,4]]
        // Output: [[1,7]]
        int[][] intervals = new int[][]{{4, 7}, {1, 4}};
        int[][] expected = new int[][]{{1, 7}};

        int[][] actual = solution.merge(intervals);

        assertArrayEquals(expected, actual);
    }
}
