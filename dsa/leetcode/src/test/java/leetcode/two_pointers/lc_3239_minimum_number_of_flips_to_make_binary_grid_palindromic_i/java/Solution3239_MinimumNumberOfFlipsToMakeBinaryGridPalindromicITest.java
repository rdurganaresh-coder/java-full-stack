package leetcode.two_pointers.lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI}.
 * Problem: Minimum Number of Flips to Make Binary Grid Palindromic I - https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicITest {

    private final Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI solution = new Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0],[0,0,0],[0,0,1]]
        // Output: 2
        int[][] grid = new int[][]{{1, 0, 0}, {0, 0, 0}, {0, 0, 1}};
        int expected = 2;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1],[0,1],[0,0]]
        // Output: 1
        int[][] grid = new int[][]{{0, 1}, {0, 1}, {0, 0}};
        int expected = 1;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1],[0]]
        // Output: 0
        int[][] grid = new int[][]{{1}, {0}};
        int expected = 0;

        int actual = solution.minFlips(grid);

        assertEquals(expected, actual);
    }
}
