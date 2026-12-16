package leetcode.backtracking.lc_2397_maximum_rows_covered_by_columns.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2397_MaximumRowsCoveredByColumns}.
 * Problem: Maximum Rows Covered by Columns - https://leetcode.com/problems/maximum-rows-covered-by-columns/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2397_MaximumRowsCoveredByColumnsTest {

    private final Solution2397_MaximumRowsCoveredByColumns solution = new Solution2397_MaximumRowsCoveredByColumns();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[0,0,0],[1,0,1],[0,1,1],[0,0,1]], numSelect = 2
        // Output: 3
        int[][] matrix = new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 1, 1}, {0, 0, 1}};
        int numSelect = 2;
        int expected = 3;

        int actual = solution.maximumRows(matrix, numSelect);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1],[0]], numSelect = 1
        // Output: 2
        int[][] matrix = new int[][]{{1}, {0}};
        int numSelect = 1;
        int expected = 2;

        int actual = solution.maximumRows(matrix, numSelect);

        assertEquals(expected, actual);
    }
}
