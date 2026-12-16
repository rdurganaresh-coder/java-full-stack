package leetcode.arrays.lc_3487_maximum_unique_subarray_sum_after_deletion.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2}.
 * Problem: Maximum Unique Subarray Sum After Deletion - https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2Test {

    private final Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2 solution = new Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 15
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int expected = 15;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,0,1,1]
        // Output: 1
        int[] nums = new int[]{1, 1, 0, 1, 1};
        int expected = 1;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,-1,-2,1,0,-1]
        // Output: 3
        int[] nums = new int[]{1, 2, -1, -2, 1, 0, -1};
        int expected = 3;

        int actual = solution.maxSum(nums);

        assertEquals(expected, actual);
    }
}
