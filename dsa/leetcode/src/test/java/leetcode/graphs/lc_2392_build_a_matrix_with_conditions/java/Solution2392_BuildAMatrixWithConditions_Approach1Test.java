package leetcode.graphs.lc_2392_build_a_matrix_with_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2392_BuildAMatrixWithConditions_Approach1}.
 * Problem: Build a Matrix With Conditions - https://leetcode.com/problems/build-a-matrix-with-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2392_BuildAMatrixWithConditions_Approach1Test {

    private final Solution2392_BuildAMatrixWithConditions_Approach1 solution = new Solution2392_BuildAMatrixWithConditions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]]
        // Output: [[3,0,0],[0,0,1],[0,2,0]]
        int k = 3;
        int[][] rowConditions = new int[][]{{1, 2}, {3, 2}};
        int[][] colConditions = new int[][]{{2, 1}, {3, 2}};
        int[][] expected = new int[][]{{3, 0, 0}, {0, 0, 1}, {0, 2, 0}};

        int[][] actual = solution.buildMatrix(k, rowConditions, colConditions);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 3, rowConditions = [[1,2],[2,3],[3,1],[2,3]], colConditions = [[2,1]]
        // Output: []
        int k = 3;
        int[][] rowConditions = new int[][]{{1, 2}, {2, 3}, {3, 1}, {2, 3}};
        int[][] colConditions = new int[][]{{2, 1}};
        int[][] expected = new int[][]{};

        int[][] actual = solution.buildMatrix(k, rowConditions, colConditions);

        assertArrayEquals(expected, actual);
    }
}
