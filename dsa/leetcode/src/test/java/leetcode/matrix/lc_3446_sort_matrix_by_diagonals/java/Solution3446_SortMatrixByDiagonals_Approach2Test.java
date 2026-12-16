package leetcode.matrix.lc_3446_sort_matrix_by_diagonals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3446_SortMatrixByDiagonals_Approach2}.
 * Problem: Sort Matrix by Diagonals - https://leetcode.com/problems/sort-matrix-by-diagonals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3446_SortMatrixByDiagonals_Approach2Test {

    private final Solution3446_SortMatrixByDiagonals_Approach2 solution = new Solution3446_SortMatrixByDiagonals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,7,3],[9,8,2],[4,5,6]]
        // Output: [[8,2,3],[9,6,7],[4,5,1]]
        int[][] matrix = new int[][]{{1, 7, 3}, {9, 8, 2}, {4, 5, 6}};
        int[][] expected = new int[][]{{8, 2, 3}, {9, 6, 7}, {4, 5, 1}};

        int[][] actual = solution.sortMatrix(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1],[1,2]]
        // Output: [[2,1],[1,0]]
        int[][] matrix = new int[][]{{0, 1}, {1, 2}};
        int[][] expected = new int[][]{{2, 1}, {1, 0}};

        int[][] actual = solution.sortMatrix(matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1]]
        // Output: [[1]]
        int[][] matrix = new int[][]{{1}};
        int[][] expected = new int[][]{{1}};

        int[][] actual = solution.sortMatrix(matrix);

        assertArrayEquals(expected, actual);
    }
}
