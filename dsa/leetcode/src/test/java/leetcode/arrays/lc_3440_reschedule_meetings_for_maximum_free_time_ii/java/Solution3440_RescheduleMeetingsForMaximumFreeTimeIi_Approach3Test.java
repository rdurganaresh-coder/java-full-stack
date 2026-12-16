package leetcode.arrays.lc_3440_reschedule_meetings_for_maximum_free_time_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3}.
 * Problem: Reschedule Meetings for Maximum Free Time II - https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3Test {

    private final Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3 solution = new Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  eventTime = 5, startTime = [1,3], endTime = [2,5]
        // Output: 2
        int eventTime = 5;
        int[] startTime = new int[]{1, 3};
        int[] endTime = new int[]{2, 5};
        int expected = 2;

        int actual = solution.maxFreeTime(eventTime, startTime, endTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  eventTime = 10, startTime = [0,7,9], endTime = [1,8,10]
        // Output: 7
        int eventTime = 10;
        int[] startTime = new int[]{0, 7, 9};
        int[] endTime = new int[]{1, 8, 10};
        int expected = 7;

        int actual = solution.maxFreeTime(eventTime, startTime, endTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  eventTime = 10, startTime = [0,3,7,9], endTime = [1,4,8,10]
        // Output: 6
        int eventTime = 10;
        int[] startTime = new int[]{0, 3, 7, 9};
        int[] endTime = new int[]{1, 4, 8, 10};
        int expected = 6;

        int actual = solution.maxFreeTime(eventTime, startTime, endTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  eventTime = 5, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]
        // Output: 0
        int eventTime = 5;
        int[] startTime = new int[]{0, 1, 2, 3, 4};
        int[] endTime = new int[]{1, 2, 3, 4, 5};
        int expected = 0;

        int actual = solution.maxFreeTime(eventTime, startTime, endTime);

        assertEquals(expected, actual);
    }
}
