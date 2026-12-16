package leetcode.arrays.lc_3427_sum_of_variable_length_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3427_SumOfVariableLengthSubarrays_Approach3}.
 * Problem: Sum of Variable Length Subarrays - https://leetcode.com/problems/sum-of-variable-length-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3427_SumOfVariableLengthSubarrays_Approach3Test {

    private final Solution3427_SumOfVariableLengthSubarrays_Approach3 solution = new Solution3427_SumOfVariableLengthSubarrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1]
        // Output: 11
        int[] nums = new int[]{2, 3, 1};
        int expected = 11;

        int actual = solution.subarraySum(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,1,2]
        // Output: 13
        int[] nums = new int[]{3, 1, 1, 2};
        int expected = 13;

        int actual = solution.subarraySum(nums);

        assertEquals(expected, actual);
    }
}
