package leetcode.matrix.lc_1074_number_of_submatrices_that_sum_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1074_NumberOfSubmatricesThatSumToTarget}.
 * Problem: Number of Submatrices That Sum to Target - https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1074_NumberOfSubmatricesThatSumToTargetTest {

    private final Solution1074_NumberOfSubmatricesThatSumToTarget solution = new Solution1074_NumberOfSubmatricesThatSumToTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
        // Output: 4
        int[][] matrix = new int[][]{{0, 1, 0}, {1, 1, 1}, {0, 1, 0}};
        int target = 0;
        int expected = 4;

        int actual = solution.numSubmatrixSumTarget(matrix, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,-1],[-1,1]], target = 0
        // Output: 5
        int[][] matrix = new int[][]{{1, -1}, {-1, 1}};
        int target = 0;
        int expected = 5;

        int actual = solution.numSubmatrixSumTarget(matrix, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[904]], target = 0
        // Output: 0
        int[][] matrix = new int[][]{{904}};
        int target = 0;
        int expected = 0;

        int actual = solution.numSubmatrixSumTarget(matrix, target);

        assertEquals(expected, actual);
    }
}
