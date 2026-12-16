package leetcode.trees.lc_2940_find_building_where_alice_and_bob_can_meet.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2}.
 * Problem: Find Building Where Alice and Bob Can Meet - https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2Test {

    private final Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2 solution = new Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
        // Output: [2,5,-1,5,2]
        int[] heights = new int[]{6, 4, 8, 5, 2, 7};
        int[][] queries = new int[][]{{0, 1}, {0, 3}, {2, 4}, {3, 4}, {2, 2}};
        int[] expected = new int[]{2, 5, -1, 5, 2};

        int[] actual = solution.leftmostBuildingQueries(heights, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
        // Output: [7,6,-1,4,6]
        int[] heights = new int[]{5, 3, 8, 2, 6, 1, 4, 6};
        int[][] queries = new int[][]{{0, 7}, {3, 5}, {5, 2}, {3, 0}, {1, 6}};
        int[] expected = new int[]{7, 6, -1, 4, 6};

        int[] actual = solution.leftmostBuildingQueries(heights, queries);

        assertArrayEquals(expected, actual);
    }
}
