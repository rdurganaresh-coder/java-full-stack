package leetcode.dp.lc_1883_minimum_skips_to_arrive_at_meeting_on_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1883_MinimumSkipsToArriveAtMeetingOnTime}.
 * Problem: Minimum Skips to Arrive at Meeting On Time - https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1883_MinimumSkipsToArriveAtMeetingOnTimeTest {

    private final Solution1883_MinimumSkipsToArriveAtMeetingOnTime solution = new Solution1883_MinimumSkipsToArriveAtMeetingOnTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dist = [1,3,2], speed = 4, hoursBefore = 2
        // Output: 1
        int[] dist = new int[]{1, 3, 2};
        int speed = 4;
        int hoursBefore = 2;
        int expected = 1;

        int actual = solution.minSkips(dist, speed, hoursBefore);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dist = [7,3,5,5], speed = 2, hoursBefore = 10
        // Output: 2
        int[] dist = new int[]{7, 3, 5, 5};
        int speed = 2;
        int hoursBefore = 10;
        int expected = 2;

        int actual = solution.minSkips(dist, speed, hoursBefore);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  dist = [7,3,5,5], speed = 1, hoursBefore = 10
        // Output: -1
        int[] dist = new int[]{7, 3, 5, 5};
        int speed = 1;
        int hoursBefore = 10;
        int expected = -1;

        int actual = solution.minSkips(dist, speed, hoursBefore);

        assertEquals(expected, actual);
    }
}
