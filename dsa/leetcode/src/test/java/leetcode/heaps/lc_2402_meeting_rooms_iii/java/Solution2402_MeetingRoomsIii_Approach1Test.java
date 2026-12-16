package leetcode.heaps.lc_2402_meeting_rooms_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2402_MeetingRoomsIii_Approach1}.
 * Problem: Meeting Rooms III - https://leetcode.com/problems/meeting-rooms-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2402_MeetingRoomsIii_Approach1Test {

    private final Solution2402_MeetingRoomsIii_Approach1 solution = new Solution2402_MeetingRoomsIii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]]
        // Output: 0
        int n = 2;
        int[][] meetings = new int[][]{{0, 10}, {1, 5}, {2, 7}, {3, 4}};
        int expected = 0;

        int actual = solution.mostBooked(n, meetings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, meetings = [[1,20],[2,10],[3,5],[4,9],[6,8]]
        // Output: 1
        int n = 3;
        int[][] meetings = new int[][]{{1, 20}, {2, 10}, {3, 5}, {4, 9}, {6, 8}};
        int expected = 1;

        int actual = solution.mostBooked(n, meetings);

        assertEquals(expected, actual);
    }
}
