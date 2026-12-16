package leetcode.matrix.lc_1559_detect_cycles_in_2d_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1559_DetectCyclesIn2dGrid_Approach1}.
 * Problem: Detect Cycles in 2D Grid - https://leetcode.com/problems/detect-cycles-in-2d-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1559_DetectCyclesIn2dGrid_Approach1Test {

    private final Solution1559_DetectCyclesIn2dGrid_Approach1 solution = new Solution1559_DetectCyclesIn2dGrid_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [["a","a","a","a"],["a","b","b","a"],["a","b","b","a"],["a","a","a","a"]]
        // Output: true
        char[][] grid = new char[][]{{'a', 'a', 'a', 'a'}, {'a', 'b', 'b', 'a'}, {'a', 'b', 'b', 'a'}, {'a', 'a', 'a', 'a'}};
        boolean expected = true;

        boolean actual = solution.containsCycle(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [["c","c","c","a"],["c","d","c","c"],["c","c","e","c"],["f","c","c","c"]]
        // Output: true
        char[][] grid = new char[][]{{'c', 'c', 'c', 'a'}, {'c', 'd', 'c', 'c'}, {'c', 'c', 'e', 'c'}, {'f', 'c', 'c', 'c'}};
        boolean expected = true;

        boolean actual = solution.containsCycle(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [["a","b","b"],["b","z","b"],["b","b","a"]]
        // Output: false
        char[][] grid = new char[][]{{'a', 'b', 'b'}, {'b', 'z', 'b'}, {'b', 'b', 'a'}};
        boolean expected = false;

        boolean actual = solution.containsCycle(grid);

        assertEquals(expected, actual);
    }
}
