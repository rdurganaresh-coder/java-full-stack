package leetcode.arrays.lc_3065_minimum_operations_to_exceed_threshold_value_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2}.
 * Problem: Minimum Operations to Exceed Threshold Value I - https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2Test {

    private final Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2 solution = new Solution3065_MinimumOperationsToExceedThresholdValueI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,11,10,1,3], k = 10
        // Output: 3
        int[] nums = new int[]{2, 11, 10, 1, 3};
        int k = 10;
        int expected = 3;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,4,9], k = 1
        // Output: 0
        int[] nums = new int[]{1, 1, 2, 4, 9};
        int k = 1;
        int expected = 0;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,4,9], k = 9
        // Output: 4
        int[] nums = new int[]{1, 1, 2, 4, 9};
        int k = 9;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
