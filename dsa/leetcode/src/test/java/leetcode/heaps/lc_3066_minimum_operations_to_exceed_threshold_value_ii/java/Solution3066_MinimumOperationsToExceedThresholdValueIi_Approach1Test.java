package leetcode.heaps.lc_3066_minimum_operations_to_exceed_threshold_value_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1}.
 * Problem: Minimum Operations to Exceed Threshold Value II - https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1Test {

    private final Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1 solution = new Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,11,10,1,3], k = 10
        // Output: 2
        int[] nums = new int[]{2, 11, 10, 1, 3};
        int k = 10;
        int expected = 2;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,4,9], k = 20
        // Output: 4
        int[] nums = new int[]{1, 1, 2, 4, 9};
        int k = 20;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
