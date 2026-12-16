package leetcode.matrix.lc_1895_largest_magic_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1895_LargestMagicSquare_Approach2}.
 * Problem: Largest Magic Square - https://leetcode.com/problems/largest-magic-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1895_LargestMagicSquare_Approach2Test {

    private final Solution1895_LargestMagicSquare_Approach2 solution = new Solution1895_LargestMagicSquare_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[7,1,4,5,6],[2,5,1,6,4],[1,5,4,3,2],[1,2,7,3,4]]
        // Output: 3
        int[][] grid = new int[][]{{7, 1, 4, 5, 6}, {2, 5, 1, 6, 4}, {1, 5, 4, 3, 2}, {1, 2, 7, 3, 4}};
        int expected = 3;

        int actual = solution.largestMagicSquare(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[5,1,3,1],[9,3,3,1],[1,3,3,8]]
        // Output: 2
        int[][] grid = new int[][]{{5, 1, 3, 1}, {9, 3, 3, 1}, {1, 3, 3, 8}};
        int expected = 2;

        int actual = solution.largestMagicSquare(grid);

        assertEquals(expected, actual);
    }
}
