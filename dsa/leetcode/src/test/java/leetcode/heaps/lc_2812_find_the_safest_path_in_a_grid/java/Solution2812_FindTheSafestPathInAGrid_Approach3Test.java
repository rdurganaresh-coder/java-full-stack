package leetcode.heaps.lc_2812_find_the_safest_path_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2812_FindTheSafestPathInAGrid_Approach3}.
 * Problem: Find the Safest Path in a Grid - https://leetcode.com/problems/find-the-safest-path-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2812_FindTheSafestPathInAGrid_Approach3Test {

    private final Solution2812_FindTheSafestPathInAGrid_Approach3 solution = new Solution2812_FindTheSafestPathInAGrid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0],[0,0,0],[0,0,1]]
        // Output: 0
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(1, 0, 0), List.of(0, 0, 0), List.of(0, 0, 1)));
        int expected = 0;

        int actual = solution.maximumSafenessFactor(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,1],[0,0,0],[0,0,0]]
        // Output: 2
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(0, 0, 1), List.of(0, 0, 0), List.of(0, 0, 0)));
        int expected = 2;

        int actual = solution.maximumSafenessFactor(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]
        // Output: 2
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(0, 0, 0, 1), List.of(0, 0, 0, 0), List.of(0, 0, 0, 0), List.of(1, 0, 0, 0)));
        int expected = 2;

        int actual = solution.maximumSafenessFactor(grid);

        assertEquals(expected, actual);
    }
}
