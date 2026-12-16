package leetcode.two_pointers.lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi}.
 * Problem: Minimum Number of Flips to Make Binary Grid Palindromic II - https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIiTest {

    private final Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi solution = new Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0],[0,1,0],[0,0,1]]
        // Output: 3
        int[][] grid = new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        int expected = 3;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1],[0,1],[0,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1}, {0, 1}, {0, 0}};
        int expected = 2;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1],[1]]
        // Output: 2
        int[][] grid = new int[][]{{1}, {1}};
        int expected = 2;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }
}
