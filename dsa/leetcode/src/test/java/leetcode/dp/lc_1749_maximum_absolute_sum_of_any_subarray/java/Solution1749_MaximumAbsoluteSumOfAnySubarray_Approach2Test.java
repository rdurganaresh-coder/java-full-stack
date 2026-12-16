package leetcode.dp.lc_1749_maximum_absolute_sum_of_any_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2}.
 * Problem: Maximum Absolute Sum of Any Subarray - https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2Test {

    private final Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2 solution = new Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-3,2,3,-4]
        // Output: 5
        int[] nums = new int[]{1, -3, 2, 3, -4};
        int expected = 5;

        int actual = solution.maxAbsoluteSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,-5,1,-4,3,-2]
        // Output: 8
        int[] nums = new int[]{2, -5, 1, -4, 3, -2};
        int expected = 8;

        int actual = solution.maxAbsoluteSum(nums);

        assertEquals(expected, actual);
    }
}
