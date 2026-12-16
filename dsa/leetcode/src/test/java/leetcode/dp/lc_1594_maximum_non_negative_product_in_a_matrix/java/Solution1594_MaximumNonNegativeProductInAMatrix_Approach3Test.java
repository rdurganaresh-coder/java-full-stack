package leetcode.dp.lc_1594_maximum_non_negative_product_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1594_MaximumNonNegativeProductInAMatrix_Approach3}.
 * Problem: Maximum Non Negative Product in a Matrix - https://leetcode.com/problems/maximum-non-negative-product-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1594_MaximumNonNegativeProductInAMatrix_Approach3Test {

    private final Solution1594_MaximumNonNegativeProductInAMatrix_Approach3 solution = new Solution1594_MaximumNonNegativeProductInAMatrix_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[-1,-2,-3],[-2,-3,-3],[-3,-3,-2]]
        // Output: -1
        int[][] grid = new int[][]{{-1, -2, -3}, {-2, -3, -3}, {-3, -3, -2}};
        int expected = -1;

        int actual = solution.maxProductPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,-2,1],[1,-2,1],[3,-4,1]]
        // Output: 8
        int[][] grid = new int[][]{{1, -2, 1}, {1, -2, 1}, {3, -4, 1}};
        int expected = 8;

        int actual = solution.maxProductPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,3],[0,-4]]
        // Output: 0
        int[][] grid = new int[][]{{1, 3}, {0, -4}};
        int expected = 0;

        int actual = solution.maxProductPath(grid);

        assertEquals(expected, actual);
    }
}
