package leetcode.dp.lc_0931_minimum_falling_path_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0931_MinimumFallingPathSum_Approach1}.
 * Problem: Minimum Falling Path Sum - https://leetcode.com/problems/minimum-falling-path-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0931_MinimumFallingPathSum_Approach1Test {

    private final Solution0931_MinimumFallingPathSum_Approach1 solution = new Solution0931_MinimumFallingPathSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[2,1,3],[6,5,4],[7,8,9]]
        // Output: 13
        int[][] matrix = new int[][]{{2, 1, 3}, {6, 5, 4}, {7, 8, 9}};
        int expected = 13;

        int actual = solution.minFallingPathSum(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[-19,57],[-40,-5]]
        // Output: -59
        int[][] matrix = new int[][]{{-19, 57}, {-40, -5}};
        int expected = -59;

        int actual = solution.minFallingPathSum(matrix);

        assertEquals(expected, actual);
    }
}
