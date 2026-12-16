package leetcode.matrix.lc_0463_island_perimeter.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0463_IslandPerimeter}.
 * Problem: Island Perimeter - https://leetcode.com/problems/island-perimeter/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0463_IslandPerimeterTest {

    private final Solution0463_IslandPerimeter solution = new Solution0463_IslandPerimeter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]
        // Output: 16
        int[][] grid = new int[][]{{0, 1, 0, 0}, {1, 1, 1, 0}, {0, 1, 0, 0}, {1, 1, 0, 0}};
        int expected = 16;

        int actual = solution.islandPerimeter(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1]]
        // Output: 4
        int[][] grid = new int[][]{{1}};
        int expected = 4;

        int actual = solution.islandPerimeter(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,0]]
        // Output: 4
        int[][] grid = new int[][]{{1, 0}};
        int expected = 4;

        int actual = solution.islandPerimeter(grid);

        assertEquals(expected, actual);
    }
}
