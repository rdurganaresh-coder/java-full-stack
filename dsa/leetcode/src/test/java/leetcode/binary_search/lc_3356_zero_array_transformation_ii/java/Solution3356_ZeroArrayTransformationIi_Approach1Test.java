package leetcode.binary_search.lc_3356_zero_array_transformation_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3356_ZeroArrayTransformationIi_Approach1}.
 * Problem: Zero Array Transformation II - https://leetcode.com/problems/zero-array-transformation-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3356_ZeroArrayTransformationIi_Approach1Test {

    private final Solution3356_ZeroArrayTransformationIi_Approach1 solution = new Solution3356_ZeroArrayTransformationIi_Approach1();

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
}
