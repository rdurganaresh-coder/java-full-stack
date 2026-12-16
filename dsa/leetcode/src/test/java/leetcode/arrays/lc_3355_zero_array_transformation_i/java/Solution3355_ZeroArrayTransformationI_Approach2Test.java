package leetcode.arrays.lc_3355_zero_array_transformation_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3355_ZeroArrayTransformationI_Approach2}.
 * Problem: Zero Array Transformation I - https://leetcode.com/problems/zero-array-transformation-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3355_ZeroArrayTransformationI_Approach2Test {

    private final Solution3355_ZeroArrayTransformationI_Approach2 solution = new Solution3355_ZeroArrayTransformationI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,1], queries = [[0,2]]
        // Output: true
        int[] nums = new int[]{1, 0, 1};
        int[][] queries = new int[][]{{0, 2}};
        boolean expected = true;

        boolean actual = solution.isZeroArray(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,2,1], queries = [[1,3],[0,2]]
        // Output: false
        int[] nums = new int[]{4, 3, 2, 1};
        int[][] queries = new int[][]{{1, 3}, {0, 2}};
        boolean expected = false;

        boolean actual = solution.isZeroArray(nums, queries);

        assertEquals(expected, actual);
    }
}
