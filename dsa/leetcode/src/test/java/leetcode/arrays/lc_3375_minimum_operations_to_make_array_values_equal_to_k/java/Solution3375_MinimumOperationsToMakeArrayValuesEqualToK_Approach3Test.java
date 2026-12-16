package leetcode.arrays.lc_3375_minimum_operations_to_make_array_values_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3}.
 * Problem: Minimum Operations to Make Array Values Equal to K - https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3Test {

    private final Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3 solution = new Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,5,4,5], k = 2
        // Output: 2
        int[] nums = new int[]{5, 2, 5, 4, 5};
        int k = 2;
        int expected = 2;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,2], k = 2
        // Output: -1
        int[] nums = new int[]{2, 1, 2};
        int k = 2;
        int expected = -1;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [9,7,5,3], k = 1
        // Output: 4
        int[] nums = new int[]{9, 7, 5, 3};
        int k = 1;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
