package leetcode.arrays.lc_3169_count_days_without_meetings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3169_CountDaysWithoutMeetings_Approach1}.
 * Problem: Count Days Without Meetings - https://leetcode.com/problems/count-days-without-meetings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3169_CountDaysWithoutMeetings_Approach1Test {

    private final Solution3169_CountDaysWithoutMeetings_Approach1 solution = new Solution3169_CountDaysWithoutMeetings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  days = 10, meetings = [[5,7],[1,3],[9,10]]
        // Output: 2
        int days = 10;
        int[][] meetings = new int[][]{{5, 7}, {1, 3}, {9, 10}};
        int expected = 2;

        int actual = solution.countDays(days, meetings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  days = 5, meetings = [[2,4],[1,3]]
        // Output: 1
        int days = 5;
        int[][] meetings = new int[][]{{2, 4}, {1, 3}};
        int expected = 1;

        int actual = solution.countDays(days, meetings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  days = 6, meetings = [[1,6]]
        // Output: 0
        int days = 6;
        int[][] meetings = new int[][]{{1, 6}};
        int expected = 0;

        int actual = solution.countDays(days, meetings);

        assertEquals(expected, actual);
    }
}
