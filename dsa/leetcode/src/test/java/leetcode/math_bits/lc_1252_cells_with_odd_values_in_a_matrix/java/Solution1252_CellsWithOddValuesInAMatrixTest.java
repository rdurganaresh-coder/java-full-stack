package leetcode.math_bits.lc_1252_cells_with_odd_values_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1252_CellsWithOddValuesInAMatrix}.
 * Problem: Cells with Odd Values in a Matrix - https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1252_CellsWithOddValuesInAMatrixTest {

    private final Solution1252_CellsWithOddValuesInAMatrix solution = new Solution1252_CellsWithOddValuesInAMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 2, n = 3, indices = [[0,1],[1,1]]
        // Output: 6
        int m = 2;
        int n = 3;
        int[][] indices = new int[][]{{0, 1}, {1, 1}};
        int expected = 6;

        int actual = solution.oddCells(m, n, indices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 2, n = 2, indices = [[1,1],[0,0]]
        // Output: 0
        int m = 2;
        int n = 2;
        int[][] indices = new int[][]{{1, 1}, {0, 0}};
        int expected = 0;

        int actual = solution.oddCells(m, n, indices);

        assertEquals(expected, actual);
    }
}
