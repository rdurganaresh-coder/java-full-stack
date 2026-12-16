package leetcode.heaps.lc_0778_swim_in_rising_water.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0778_SwimInRisingWater_Approach1}.
 * Problem: Swim in Rising Water - https://leetcode.com/problems/swim-in-rising-water/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0778_SwimInRisingWater_Approach1Test {

    private final Solution0778_SwimInRisingWater_Approach1 solution = new Solution0778_SwimInRisingWater_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,2],[1,3]]
        // Output: 3
        int[][] grid = new int[][]{{0, 2}, {1, 3}};
        int expected = 3;

        int actual = solution.swimInWater(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,2,3,4],[24,23,22,21,5],[12,13,14,15,16],[11,17,18,19,20],[10,9,8,7,6]]
        // Output: 16
        int[][] grid = new int[][]{{0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16}, {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}};
        int expected = 16;

        int actual = solution.swimInWater(grid);

        assertEquals(expected, actual);
    }
}
