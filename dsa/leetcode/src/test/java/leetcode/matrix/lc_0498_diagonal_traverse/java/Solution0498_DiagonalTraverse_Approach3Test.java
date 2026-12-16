package leetcode.matrix.lc_0498_diagonal_traverse.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0498_DiagonalTraverse_Approach3}.
 * Problem: Diagonal Traverse - https://leetcode.com/problems/diagonal-traverse/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0498_DiagonalTraverse_Approach3Test {

    private final Solution0498_DiagonalTraverse_Approach3 solution = new Solution0498_DiagonalTraverse_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [1,2,4,7,5,3,6,8,9]
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[] expected = new int[]{1, 2, 4, 7, 5, 3, 6, 8, 9};

        int[] actual = solution.findDiagonalOrder(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,2],[3,4]]
        // Output: [1,2,3,4]
        int[][] matrix = new int[][]{{1, 2}, {3, 4}};
        int[] expected = new int[]{1, 2, 3, 4};

        int[] actual = solution.findDiagonalOrder(matrix);

        assertArrayEquals(expected, actual);
    }
}
