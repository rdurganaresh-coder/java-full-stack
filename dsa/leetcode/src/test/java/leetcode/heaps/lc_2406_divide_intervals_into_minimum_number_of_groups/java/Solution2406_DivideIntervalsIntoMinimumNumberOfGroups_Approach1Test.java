package leetcode.heaps.lc_2406_divide_intervals_into_minimum_number_of_groups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1}.
 * Problem: Divide Intervals Into Minimum Number of Groups - https://leetcode.com/problems/divide-intervals-into-minimum-number-of-groups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1Test {

    private final Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1 solution = new Solution2406_DivideIntervalsIntoMinimumNumberOfGroups_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  intervals = [[5,10],[6,8],[1,5],[2,3],[1,10]]
        // Output: 3
        int[][] intervals = new int[][]{{5, 10}, {6, 8}, {1, 5}, {2, 3}, {1, 10}};
        int expected = 3;

        int actual = solution.minGroups(intervals);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  intervals = [[1,3],[5,6],[8,10],[11,13]]
        // Output: 1
        int[][] intervals = new int[][]{{1, 3}, {5, 6}, {8, 10}, {11, 13}};
        int expected = 1;

        int actual = solution.minGroups(intervals);

        assertEquals(expected, actual);
    }
}
