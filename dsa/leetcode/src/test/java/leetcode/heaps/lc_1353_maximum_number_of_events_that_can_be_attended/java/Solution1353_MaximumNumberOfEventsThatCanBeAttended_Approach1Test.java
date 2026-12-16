package leetcode.heaps.lc_1353_maximum_number_of_events_that_can_be_attended.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1}.
 * Problem: Maximum Number of Events That Can Be Attended - https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1Test {

    private final Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1 solution = new Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  events = [[1,2],[2,3],[3,4]]
        // Output: 3
        int[][] events = new int[][]{{1, 2}, {2, 3}, {3, 4}};
        int expected = 3;

        int actual = solution.maxEvents(events);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  events= [[1,2],[2,3],[3,4],[1,2]]
        // Output: 4
        int[][] events = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 2}};
        int expected = 4;

        int actual = solution.maxEvents(events);

        assertEquals(expected, actual);
    }
}
