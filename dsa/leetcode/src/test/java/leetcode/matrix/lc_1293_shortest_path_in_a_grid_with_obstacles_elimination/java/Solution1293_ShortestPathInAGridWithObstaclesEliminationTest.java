package leetcode.matrix.lc_1293_shortest_path_in_a_grid_with_obstacles_elimination.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1293_ShortestPathInAGridWithObstaclesElimination}.
 * Problem: Shortest Path in a Grid with Obstacles Elimination - https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1293_ShortestPathInAGridWithObstaclesEliminationTest {

    private final Solution1293_ShortestPathInAGridWithObstaclesElimination solution = new Solution1293_ShortestPathInAGridWithObstaclesElimination();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]], k = 1
        // Output: 6
        int[][] grid = new int[][]{{0, 0, 0}, {1, 1, 0}, {0, 0, 0}, {0, 1, 1}, {0, 0, 0}};
        int k = 1;
        int expected = 6;

        int actual = solution.shortestPath(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,1],[1,1,1],[1,0,0]], k = 1
        // Output: -1
        int[][] grid = new int[][]{{0, 1, 1}, {1, 1, 1}, {1, 0, 0}};
        int k = 1;
        int expected = -1;

        int actual = solution.shortestPath(grid, k);

        assertEquals(expected, actual);
    }
}
