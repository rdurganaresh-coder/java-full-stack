package leetcode.arrays.lc_2580_count_ways_to_group_overlapping_ranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2580_CountWaysToGroupOverlappingRanges}.
 * Problem: Count Ways to Group Overlapping Ranges - https://leetcode.com/problems/count-ways-to-group-overlapping-ranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2580_CountWaysToGroupOverlappingRangesTest {

    private final Solution2580_CountWaysToGroupOverlappingRanges solution = new Solution2580_CountWaysToGroupOverlappingRanges();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ranges = [[6,10],[5,15]]
        // Output: 2
        int[][] ranges = new int[][]{{6, 10}, {5, 15}};
        int expected = 2;

        int actual = solution.countWays(ranges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ranges = [[1,3],[10,20],[2,5],[4,8]]
        // Output: 4
        int[][] ranges = new int[][]{{1, 3}, {10, 20}, {2, 5}, {4, 8}};
        int expected = 4;

        int actual = solution.countWays(ranges);

        assertEquals(expected, actual);
    }
}
