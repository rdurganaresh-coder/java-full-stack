package leetcode.graphs.lc_3342_find_minimum_time_to_reach_last_room_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3}.
 * Problem: Find Minimum Time to Reach Last Room II - https://leetcode.com/problems/find-minimum-time-to-reach-last-room-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3Test {

    private final Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3 solution = new Solution3342_FindMinimumTimeToReachLastRoomIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  moveTime = [[0,4],[4,4]]
        // Output: 7
        int[][] moveTime = new int[][]{{0, 4}, {4, 4}};
        int expected = 7;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  moveTime = [[0,0,0,0],[0,0,0,0]]
        // Output: 6
        int[][] moveTime = new int[][]{{0, 0, 0, 0}, {0, 0, 0, 0}};
        int expected = 6;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  moveTime = [[0,1],[1,2]]
        // Output: 4
        int[][] moveTime = new int[][]{{0, 1}, {1, 2}};
        int expected = 4;

        int actual = solution.minTimeToReach(moveTime);

        assertEquals(expected, actual);
    }
}
