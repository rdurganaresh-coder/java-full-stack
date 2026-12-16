package leetcode.matrix.lc_2428_maximum_sum_of_an_hourglass.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2428_MaximumSumOfAnHourglass_Approach1}.
 * Problem: Maximum Sum of an Hourglass - https://leetcode.com/problems/maximum-sum-of-an-hourglass/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2428_MaximumSumOfAnHourglass_Approach1Test {

    private final Solution2428_MaximumSumOfAnHourglass_Approach1 solution = new Solution2428_MaximumSumOfAnHourglass_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[6,2,1,3],[4,2,1,5],[9,2,8,7],[4,1,2,9]]
        // Output: 30
        int[][] grid = new int[][]{{6, 2, 1, 3}, {4, 2, 1, 5}, {9, 2, 8, 7}, {4, 1, 2, 9}};
        int expected = 30;

        int actual = solution.maxSum(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: 35
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int expected = 35;

        int actual = solution.maxSum(grid);

        assertEquals(expected, actual);
    }
}
