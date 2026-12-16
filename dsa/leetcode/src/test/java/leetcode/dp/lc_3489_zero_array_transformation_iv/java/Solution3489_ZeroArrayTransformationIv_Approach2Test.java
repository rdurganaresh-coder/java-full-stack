package leetcode.dp.lc_3489_zero_array_transformation_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3489_ZeroArrayTransformationIv_Approach2}.
 * Problem: Zero Array Transformation IV - https://leetcode.com/problems/zero-array-transformation-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3489_ZeroArrayTransformationIv_Approach2Test {

    private final Solution3489_ZeroArrayTransformationIv_Approach2 solution = new Solution3489_ZeroArrayTransformationIv_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]
        // Output: 2
        int[] nums = new int[]{2, 0, 2};
        int[][] queries = new int[][]{{0, 2, 1}, {0, 2, 1}, {1, 1, 3}};
        int expected = 2;

        int actual = solution.minZeroArray(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]
        // Output: -1
        int[] nums = new int[]{4, 3, 2, 1};
        int[][] queries = new int[][]{{1, 3, 2}, {0, 2, 1}};
        int expected = -1;

        int actual = solution.minZeroArray(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,2,1], queries = [[0,1,1],[1,2,1],[2,3,2],[3,4,1],[4,4,1]]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 2, 1};
        int[][] queries = new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 2}, {3, 4, 1}, {4, 4, 1}};
        int expected = 4;

        int actual = solution.minZeroArray(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  nums = [1,2,3,2,6], queries = [[0,1,1],[0,2,1],[1,4,2],[4,4,4],[3,4,1],[4,4,5]]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 2, 6};
        int[][] queries = new int[][]{{0, 1, 1}, {0, 2, 1}, {1, 4, 2}, {4, 4, 4}, {3, 4, 1}, {4, 4, 5}};
        int expected = 4;

        int actual = solution.minZeroArray(nums, queries);

        assertEquals(expected, actual);
    }
}
