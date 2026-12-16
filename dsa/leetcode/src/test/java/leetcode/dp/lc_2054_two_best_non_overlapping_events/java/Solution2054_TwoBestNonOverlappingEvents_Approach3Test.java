package leetcode.dp.lc_2054_two_best_non_overlapping_events.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2054_TwoBestNonOverlappingEvents_Approach3}.
 * Problem: Two Best Non-Overlapping Events - https://leetcode.com/problems/two-best-non-overlapping-events/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2054_TwoBestNonOverlappingEvents_Approach3Test {

    private final Solution2054_TwoBestNonOverlappingEvents_Approach3 solution = new Solution2054_TwoBestNonOverlappingEvents_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  events = [[1,3,2],[4,5,2],[2,4,3]]
        // Output: 4
        int[][] events = new int[][]{{1, 3, 2}, {4, 5, 2}, {2, 4, 3}};
        int expected = 4;

        int actual = solution.maxTwoEvents(events);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  events = [[1,3,2],[4,5,2],[1,5,5]]
        // Output: 5
        int[][] events = new int[][]{{1, 3, 2}, {4, 5, 2}, {1, 5, 5}};
        int expected = 5;

        int actual = solution.maxTwoEvents(events);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  events = [[1,5,3],[1,5,1],[6,6,5]]
        // Output: 8
        int[][] events = new int[][]{{1, 5, 3}, {1, 5, 1}, {6, 6, 5}};
        int expected = 8;

        int actual = solution.maxTwoEvents(events);

        assertEquals(expected, actual);
    }
}
