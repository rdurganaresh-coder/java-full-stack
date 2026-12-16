package leetcode.two_pointers.lc_3439_reschedule_meetings_for_maximum_free_time_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1}.
 * Problem: Reschedule Meetings for Maximum Free Time I - https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1Test {

    private final Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1 solution = new Solution3439_RescheduleMeetingsForMaximumFreeTimeI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  eventTime = 5, k = 1, startTime = [1,3], endTime = [2,5]
        // Output: 2
        int eventTime = 5;
        int k = 1;
        int[] startTime = new int[]{1, 3};
        int[] endTime = new int[]{2, 5};
        int expected = 2;

        int actual = solution.maxFreeTime(eventTime, k, startTime, endTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  eventTime = 10, k = 1, startTime = [0,2,9], endTime = [1,4,10]
        // Output: 6
        int eventTime = 10;
        int k = 1;
        int[] startTime = new int[]{0, 2, 9};
        int[] endTime = new int[]{1, 4, 10};
        int expected = 6;

        int actual = solution.maxFreeTime(eventTime, k, startTime, endTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  eventTime = 5, k = 2, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]
        // Output: 0
        int eventTime = 5;
        int k = 2;
        int[] startTime = new int[]{0, 1, 2, 3, 4};
        int[] endTime = new int[]{1, 2, 3, 4, 5};
        int expected = 0;

        int actual = solution.maxFreeTime(eventTime, k, startTime, endTime);

        assertEquals(expected, actual);
    }
}
