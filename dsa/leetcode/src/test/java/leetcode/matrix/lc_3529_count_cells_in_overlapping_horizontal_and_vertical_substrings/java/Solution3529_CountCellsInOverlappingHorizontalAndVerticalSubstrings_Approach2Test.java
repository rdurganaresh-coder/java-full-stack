package leetcode.matrix.lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2}.
 * Problem: Count Cells in Overlapping Horizontal and Vertical Substrings - https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2Test {

    private final Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2 solution = new Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [["a","a","c","c"],["b","b","b","c"],["a","a","b","a"],["c","a","a","c"],["a","a","b","a"]], pattern = "abaca"
        // Output: 1
        char[][] grid = new char[][]{{'a', 'a', 'c', 'c'}, {'b', 'b', 'b', 'c'}, {'a', 'a', 'b', 'a'}, {'c', 'a', 'a', 'c'}, {'a', 'a', 'b', 'a'}};
        String pattern = "abaca";
        int expected = 1;

        int actual = solution.countCells(grid, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [["c","a","a","a"],["a","a","b","a"],["b","b","a","a"],["a","a","b","a"]], pattern = "aba"
        // Output: 4
        char[][] grid = new char[][]{{'c', 'a', 'a', 'a'}, {'a', 'a', 'b', 'a'}, {'b', 'b', 'a', 'a'}, {'a', 'a', 'b', 'a'}};
        String pattern = "aba";
        int expected = 4;

        int actual = solution.countCells(grid, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [["a"]], pattern = "a"
        // Output: 1
        char[][] grid = new char[][]{{'a'}};
        String pattern = "a";
        int expected = 1;

        int actual = solution.countCells(grid, pattern);

        assertEquals(expected, actual);
    }
}
