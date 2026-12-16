package leetcode.math_bits.lc_3512_minimum_operations_to_make_array_sum_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2}.
 * Problem: Minimum Operations to Make Array Sum Divisible by K - https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2Test {

    private final Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2 solution = new Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,9,7], k = 5
        // Output: 4
        int[] nums = new int[]{3, 9, 7};
        int k = 5;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,1,3], k = 4
        // Output: 0
        int[] nums = new int[]{4, 1, 3};
        int k = 4;
        int expected = 0;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2], k = 6
        // Output: 5
        int[] nums = new int[]{3, 2};
        int k = 6;
        int expected = 5;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
