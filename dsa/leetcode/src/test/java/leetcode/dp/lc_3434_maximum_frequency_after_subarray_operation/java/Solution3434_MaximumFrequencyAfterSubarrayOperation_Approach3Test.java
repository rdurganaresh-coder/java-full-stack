package leetcode.dp.lc_3434_maximum_frequency_after_subarray_operation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3}.
 * Problem: Maximum Frequency After Subarray Operation - https://leetcode.com/problems/maximum-frequency-after-subarray-operation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3Test {

    private final Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3 solution = new Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6], k = 1
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int k = 1;
        int expected = 2;

        int actual = solution.maxFrequency(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,2,3,4,5,5,4,3,2,2], k = 10
        // Output: 4
        int[] nums = new int[]{10, 2, 3, 4, 5, 5, 4, 3, 2, 2};
        int k = 10;
        int expected = 4;

        int actual = solution.maxFrequency(nums, k);

        assertEquals(expected, actual);
    }
}
