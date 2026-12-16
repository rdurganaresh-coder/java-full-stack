package leetcode.matrix.lc_0840_magic_squares_in_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0840_MagicSquaresInGrid_Approach2}.
 * Problem: Magic Squares In Grid - https://leetcode.com/problems/magic-squares-in-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0840_MagicSquaresInGrid_Approach2Test {

    private final Solution0840_MagicSquaresInGrid_Approach2 solution = new Solution0840_MagicSquaresInGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[4,3,8,4],[9,5,1,9],[2,7,6,2]]
        // Output: 1
        int[][] grid = new int[][]{{4, 3, 8, 4}, {9, 5, 1, 9}, {2, 7, 6, 2}};
        int expected = 1;

        int actual = solution.numMagicSquaresInside(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[8]]
        // Output: 0
        int[][] grid = new int[][]{{8}};
        int expected = 0;

        int actual = solution.numMagicSquaresInside(grid);

        assertEquals(expected, actual);
    }
}
