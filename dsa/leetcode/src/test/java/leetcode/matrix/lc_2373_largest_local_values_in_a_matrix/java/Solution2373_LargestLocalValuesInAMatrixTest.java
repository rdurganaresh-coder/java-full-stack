package leetcode.matrix.lc_2373_largest_local_values_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2373_LargestLocalValuesInAMatrix}.
 * Problem: Largest Local Values in a Matrix - https://leetcode.com/problems/largest-local-values-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2373_LargestLocalValuesInAMatrixTest {

    private final Solution2373_LargestLocalValuesInAMatrix solution = new Solution2373_LargestLocalValuesInAMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[9,9,8,1],[5,6,2,6],[8,2,6,4],[6,2,2,2]]
        // Output: [[9,9],[8,6]]
        int[][] grid = new int[][]{{9, 9, 8, 1}, {5, 6, 2, 6}, {8, 2, 6, 4}, {6, 2, 2, 2}};
        int[][] expected = new int[][]{{9, 9}, {8, 6}};

        int[][] actual = solution.largestLocal(grid);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1,1,1],[1,1,1,1,1],[1,1,2,1,1],[1,1,1,1,1],[1,1,1,1,1]]
        // Output: [[2,2,2],[2,2,2],[2,2,2]]
        int[][] grid = new int[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 2, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}};
        int[][] expected = new int[][]{{2, 2, 2}, {2, 2, 2}, {2, 2, 2}};

        int[][] actual = solution.largestLocal(grid);

        assertArrayEquals(expected, actual);
    }
}
