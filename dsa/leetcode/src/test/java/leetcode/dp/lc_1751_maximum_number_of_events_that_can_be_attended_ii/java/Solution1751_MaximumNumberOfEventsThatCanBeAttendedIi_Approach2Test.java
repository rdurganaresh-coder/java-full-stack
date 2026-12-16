package leetcode.dp.lc_1751_maximum_number_of_events_that_can_be_attended_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2}.
 * Problem: Maximum Number of Events That Can Be Attended II - https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2Test {

    private final Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2 solution = new Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  events = [[1,2,4],[3,4,3],[2,3,1]], k = 2
        // Output: 7
        int[][] events = new int[][]{{1, 2, 4}, {3, 4, 3}, {2, 3, 1}};
        int k = 2;
        int expected = 7;

        int actual = solution.maxValue(events, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  events = [[1,2,4],[3,4,3],[2,3,10]], k = 2
        // Output: 10
        int[][] events = new int[][]{{1, 2, 4}, {3, 4, 3}, {2, 3, 10}};
        int k = 2;
        int expected = 10;

        int actual = solution.maxValue(events, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  events = [[1,1,1],[2,2,2],[3,3,3],[4,4,4]], k = 3
        // Output: 9
        int[][] events = new int[][]{{1, 1, 1}, {2, 2, 2}, {3, 3, 3}, {4, 4, 4}};
        int k = 3;
        int expected = 9;

        int actual = solution.maxValue(events, k);

        assertEquals(expected, actual);
    }
}
