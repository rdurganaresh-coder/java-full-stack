package leetcode.matrix.lc_0695_max_area_of_island.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0695_MaxAreaOfIsland_Approach1}.
 * Problem: Max Area of Island - https://leetcode.com/problems/max-area-of-island/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0695_MaxAreaOfIsland_Approach1Test {

    private final Solution0695_MaxAreaOfIsland_Approach1 solution = new Solution0695_MaxAreaOfIsland_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,1,1,0,1,0,0,0,0,0,0,0,0],[0,1,0,0,1,1,0,0,1,0,1,0,0],[0,1,0,0,1,1,0,0,1,1,1,0,0],[0,0,0,0,0,0,0,0,0,0,1,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0],[0,0,0,0,0,0,0,1,1,0,0,0,0]]
        // Output: 6
        int[][] grid = new int[][]{{0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0}, {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}};
        int expected = 6;

        int actual = solution.maxAreaOfIsland(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,0,0,0,0,0,0]]
        // Output: 0
        int[][] grid = new int[][]{{0, 0, 0, 0, 0, 0, 0, 0}};
        int expected = 0;

        int actual = solution.maxAreaOfIsland(grid);

        assertEquals(expected, actual);
    }
}
