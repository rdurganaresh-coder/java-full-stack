package leetcode.heaps.lc_1851_minimum_interval_to_include_each_query.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1851_MinimumIntervalToIncludeEachQuery_Approach3}.
 * Problem: Minimum Interval to Include Each Query - https://leetcode.com/problems/minimum-interval-to-include-each-query/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1851_MinimumIntervalToIncludeEachQuery_Approach3Test {

    private final Solution1851_MinimumIntervalToIncludeEachQuery_Approach3 solution = new Solution1851_MinimumIntervalToIncludeEachQuery_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
        // Output: [3,3,1,4]
        int[][] intervals = new int[][]{{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        int[] queries = new int[]{2, 3, 4, 5};
        int[] expected = new int[]{3, 3, 1, 4};

        int[] actual = solution.minInterval(intervals, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22]
        // Output: [2,-1,4,6]
        int[][] intervals = new int[][]{{2, 3}, {2, 5}, {1, 8}, {20, 25}};
        int[] queries = new int[]{2, 19, 5, 22};
        int[] expected = new int[]{2, -1, 4, 6};

        int[] actual = solution.minInterval(intervals, queries);

        assertArrayEquals(expected, actual);
    }
}
