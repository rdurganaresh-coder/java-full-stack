package leetcode.trees.lc_3209_number_of_subarrays_with_and_value_of_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2}.
 * Problem: Number of Subarrays With AND Value of K - https://leetcode.com/problems/number-of-subarrays-with-and-value-of-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2Test {

    private final Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2 solution = new Solution3209_NumberOfSubarraysWithAndValueOfK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1], k = 1
        // Output: 6
        int[] nums = new int[]{1, 1, 1};
        int k = 1;
        long expected = 6L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2], k = 1
        // Output: 3
        int[] nums = new int[]{1, 1, 2};
        int k = 1;
        long expected = 3L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], k = 2
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int k = 2;
        long expected = 2L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
