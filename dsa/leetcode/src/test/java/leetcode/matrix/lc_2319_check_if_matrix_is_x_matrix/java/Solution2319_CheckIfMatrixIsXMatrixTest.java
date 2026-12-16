package leetcode.matrix.lc_2319_check_if_matrix_is_x_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2319_CheckIfMatrixIsXMatrix}.
 * Problem: Check if Matrix Is X-Matrix - https://leetcode.com/problems/check-if-matrix-is-x-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2319_CheckIfMatrixIsXMatrixTest {

    private final Solution2319_CheckIfMatrixIsXMatrix solution = new Solution2319_CheckIfMatrixIsXMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[2,0,0,1],[0,3,1,0],[0,5,2,0],[4,0,0,2]]
        // Output: true
        int[][] grid = new int[][]{{2, 0, 0, 1}, {0, 3, 1, 0}, {0, 5, 2, 0}, {4, 0, 0, 2}};
        boolean expected = true;

        boolean actual = solution.checkXMatrix(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[5,7,0],[0,3,1],[0,5,0]]
        // Output: false
        int[][] grid = new int[][]{{5, 7, 0}, {0, 3, 1}, {0, 5, 0}};
        boolean expected = false;

        boolean actual = solution.checkXMatrix(grid);

        assertEquals(expected, actual);
    }
}
