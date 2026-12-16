package leetcode.graphs.lc_2290_minimum_obstacle_removal_to_reach_corner.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2290_MinimumObstacleRemovalToReachCorner_Approach1}.
 * Problem: Minimum Obstacle Removal to Reach Corner - https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2290_MinimumObstacleRemovalToReachCorner_Approach1Test {

    private final Solution2290_MinimumObstacleRemovalToReachCorner_Approach1 solution = new Solution2290_MinimumObstacleRemovalToReachCorner_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,1],[1,1,0],[1,1,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1, 1}, {1, 1, 0}, {1, 1, 0}};
        int expected = 2;

        int actual = solution.minimumObstacles(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]]
        // Output: 0
        int[][] grid = new int[][]{{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}};
        int expected = 0;

        int actual = solution.minimumObstacles(grid);

        assertEquals(expected, actual);
    }
}
