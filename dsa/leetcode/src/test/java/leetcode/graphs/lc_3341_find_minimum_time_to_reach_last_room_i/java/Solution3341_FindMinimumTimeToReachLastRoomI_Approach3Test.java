package leetcode.graphs.lc_3341_find_minimum_time_to_reach_last_room_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3341_FindMinimumTimeToReachLastRoomI_Approach3}.
 * Problem: Find Minimum Time to Reach Last Room I - https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3341_FindMinimumTimeToReachLastRoomI_Approach3Test {

    private final Solution3341_FindMinimumTimeToReachLastRoomI_Approach3 solution = new Solution3341_FindMinimumTimeToReachLastRoomI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  moveTime = [[0,4],[4,4]]
        // Output: 6
        int[][] moveTime = new int[][]{{0, 4}, {4, 4}};
        int expected = 6;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  moveTime = [[0,0,0],[0,0,0]]
        // Output: 3
        int[][] moveTime = new int[][]{{0, 0, 0}, {0, 0, 0}};
        int expected = 3;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  moveTime = [[0,1],[1,2]]
        // Output: 3
        int[][] moveTime = new int[][]{{0, 1}, {1, 2}};
        int expected = 3;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }
}
