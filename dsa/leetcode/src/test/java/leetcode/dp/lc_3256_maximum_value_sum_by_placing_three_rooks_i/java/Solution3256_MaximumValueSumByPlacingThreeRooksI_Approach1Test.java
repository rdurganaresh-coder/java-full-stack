package leetcode.dp.lc_3256_maximum_value_sum_by_placing_three_rooks_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1}.
 * Problem: Maximum Value Sum by Placing Three Rooks I - https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1Test {

    private final Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1 solution = new Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]
        // Output: 4
        int[][] board = new int[][]{{-3, 1, 1, 1}, {-3, 1, -3, 1}, {-3, 2, 1, 1}};
        long expected = 4L;

        long actual = solution.maximumValueSum(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: 15
        int[][] board = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        long expected = 15L;

        long actual = solution.maximumValueSum(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = [[1,1,1],[1,1,1],[1,1,1]]
        // Output: 3
        int[][] board = new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        long expected = 3L;

        long actual = solution.maximumValueSum(board);

        assertEquals(expected, actual);
    }
}
