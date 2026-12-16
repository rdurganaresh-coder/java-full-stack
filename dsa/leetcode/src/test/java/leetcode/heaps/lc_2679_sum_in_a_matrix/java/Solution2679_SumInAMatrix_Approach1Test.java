package leetcode.heaps.lc_2679_sum_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2679_SumInAMatrix_Approach1}.
 * Problem: Sum in a Matrix - https://leetcode.com/problems/sum-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2679_SumInAMatrix_Approach1Test {

    private final Solution2679_SumInAMatrix_Approach1 solution = new Solution2679_SumInAMatrix_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[7,2,1],[6,4,2],[6,5,3],[3,2,1]]
        // Output: 15
        int[][] nums = new int[][]{{7, 2, 1}, {6, 4, 2}, {6, 5, 3}, {3, 2, 1}};
        int expected = 15;

        int actual = solution.matrixSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1]]
        // Output: 1
        int[][] nums = new int[][]{{1}};
        int expected = 1;

        int actual = solution.matrixSum(nums);

        assertEquals(expected, actual);
    }
}
