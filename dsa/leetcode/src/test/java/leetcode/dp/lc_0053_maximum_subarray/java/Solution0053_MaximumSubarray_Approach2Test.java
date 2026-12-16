package leetcode.dp.lc_0053_maximum_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0053_MaximumSubarray_Approach2}.
 * Problem: Maximum Subarray - https://leetcode.com/problems/maximum-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0053_MaximumSubarray_Approach2Test {

    private final Solution0053_MaximumSubarray_Approach2 solution = new Solution0053_MaximumSubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-2,1,-3,4,-1,2,1,-5,4]
        // Output: 6
        int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int expected = 6;

        int actual = solution.maxSubArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1]
        // Output: 1
        int[] nums = new int[]{1};
        int expected = 1;

        int actual = solution.maxSubArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,4,-1,7,8]
        // Output: 23
        int[] nums = new int[]{5, 4, -1, 7, 8};
        int expected = 23;

        int actual = solution.maxSubArray(nums);

        assertEquals(expected, actual);
    }
}
