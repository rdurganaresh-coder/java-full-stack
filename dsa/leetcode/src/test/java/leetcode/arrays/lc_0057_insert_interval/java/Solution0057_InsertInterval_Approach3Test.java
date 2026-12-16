package leetcode.arrays.lc_0057_insert_interval.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0057_InsertInterval_Approach3}.
 * Problem: Insert Interval - https://leetcode.com/problems/insert-interval/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0057_InsertInterval_Approach3Test {

    private final Solution0057_InsertInterval_Approach3 solution = new Solution0057_InsertInterval_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[1,3],[6,9]], newInterval = [2,5]
        // Output: [[1,5],[6,9]]
        int[][] intervals = new int[][]{{1, 3}, {6, 9}};
        int[] newInterval = new int[]{2, 5};
        int[][] expected = new int[][]{{1, 5}, {6, 9}};

        int[][] actual = solution.insert(intervals, newInterval);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
        // Output: [[1,2],[3,10],[12,16]]
        int[][] intervals = new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        int[] newInterval = new int[]{4, 8};
        int[][] expected = new int[][]{{1, 2}, {3, 10}, {12, 16}};

        int[][] actual = solution.insert(intervals, newInterval);

        assertArrayEquals(expected, actual);
    }
}
