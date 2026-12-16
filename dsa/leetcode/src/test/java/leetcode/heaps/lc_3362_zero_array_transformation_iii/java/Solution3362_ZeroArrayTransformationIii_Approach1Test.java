package leetcode.heaps.lc_3362_zero_array_transformation_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3362_ZeroArrayTransformationIii_Approach1}.
 * Problem: Zero Array Transformation III - https://leetcode.com/problems/zero-array-transformation-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3362_ZeroArrayTransformationIii_Approach1Test {

    private final Solution3362_ZeroArrayTransformationIii_Approach1 solution = new Solution3362_ZeroArrayTransformationIii_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,0,2], queries = [[0,2],[0,2],[1,1]]
        // Output: 1
        int[] nums = new int[]{2, 0, 2};
        int[][] queries = new int[][]{{0, 2}, {0, 2}, {1, 1}};
        int expected = 1;

        int actual = solution.maxRemoval(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1], queries = [[1,3],[0,2],[1,3],[1,2]]
        // Output: 2
        int[] nums = new int[]{1, 1, 1, 1};
        int[][] queries = new int[][]{{1, 3}, {0, 2}, {1, 3}, {1, 2}};
        int expected = 2;

        int actual = solution.maxRemoval(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4], queries = [[0,3]]
        // Output: -1
        int[] nums = new int[]{1, 2, 3, 4};
        int[][] queries = new int[][]{{0, 3}};
        int expected = -1;

        int actual = solution.maxRemoval(nums, queries);

        assertEquals(expected, actual);
    }
}
