package leetcode.trees.lc_3454_separate_squares_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3454_SeparateSquaresIi_Approach2}.
 * Problem: Separate Squares II - https://leetcode.com/problems/separate-squares-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3454_SeparateSquaresIi_Approach2Test {

    private final Solution3454_SeparateSquaresIi_Approach2 solution = new Solution3454_SeparateSquaresIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  squares = [[0,0,1],[2,2,1]]
        // Output: 1.00000
        int[][] squares = new int[][]{{0, 0, 1}, {2, 2, 1}};
        double expected = 1.0;

        double actual = solution.separateSquares(squares);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  squares = [[0,0,2],[1,1,1]]
        // Output: 1.00000
        int[][] squares = new int[][]{{0, 0, 2}, {1, 1, 1}};
        double expected = 1.0;

        double actual = solution.separateSquares(squares);

        assertEquals(expected, actual, 1e-5);
    }
}
