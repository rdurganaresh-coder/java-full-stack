package leetcode.matrix.lc_2482_difference_between_ones_and_zeros_in_row_and_column.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1}.
 * Problem: Difference Between Ones and Zeros in Row and Column - https://leetcode.com/problems/difference-between-ones-and-zeros-in-row-and-column/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1Test {

    private final Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1 solution = new Solution2482_DifferenceBetweenOnesAndZerosInRowAndColumn_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,1],[1,0,1],[0,0,1]]
        // Output: [[0,0,4],[0,0,4],[-2,-2,2]]
        int[][] grid = new int[][]{{0, 1, 1}, {1, 0, 1}, {0, 0, 1}};
        int[][] expected = new int[][]{{0, 0, 4}, {0, 0, 4}, {-2, -2, 2}};

        int[][] actual = solution.onesMinusZeros(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[1,1,1]]
        // Output: [[5,5,5],[5,5,5]]
        int[][] grid = new int[][]{{1, 1, 1}, {1, 1, 1}};
        int[][] expected = new int[][]{{5, 5, 5}, {5, 5, 5}};

        int[][] actual = solution.onesMinusZeros(grid);

        assertArrayEquals(expected, actual);
    }
}
