package leetcode.dp.lc_2713_maximum_strictly_increasing_cells_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2713_MaximumStrictlyIncreasingCellsInAMatrix}.
 * Problem: Maximum Strictly Increasing Cells in a Matrix - https://leetcode.com/problems/maximum-strictly-increasing-cells-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2713_MaximumStrictlyIncreasingCellsInAMatrixTest {

    private final Solution2713_MaximumStrictlyIncreasingCellsInAMatrix solution = new Solution2713_MaximumStrictlyIncreasingCellsInAMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[3,1],[3,4]]
        // Output: 2
        int[][] mat = new int[][]{{3, 1}, {3, 4}};
        int expected = 2;

        int actual = solution.maxIncreasingCells(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[1,1],[1,1]]
        // Output: 1
        int[][] mat = new int[][]{{1, 1}, {1, 1}};
        int expected = 1;

        int actual = solution.maxIncreasingCells(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[3,1,6],[-9,5,7]]
        // Output: 4
        int[][] mat = new int[][]{{3, 1, 6}, {-9, 5, 7}};
        int expected = 4;

        int actual = solution.maxIncreasingCells(mat);

        assertEquals(expected, actual);
    }
}
