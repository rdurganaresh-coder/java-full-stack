package leetcode.two_pointers.lc_2461_maximum_sum_of_distinct_subarrays_with_length_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1}.
 * Problem: Maximum Sum of Distinct Subarrays With Length K - https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1Test {

    private final Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1 solution = new Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,4,2,9,9,9], k = 3
        // Output: 15
        int[] nums = new int[]{1, 5, 4, 2, 9, 9, 9};
        int k = 3;
        long expected = 15L;

        long actual = solution.maximumSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,4], k = 3
        // Output: 0
        int[] nums = new int[]{4, 4, 4};
        int k = 3;
        long expected = 0L;

        long actual = solution.maximumSubarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
