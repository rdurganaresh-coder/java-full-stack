package leetcode.trees.lc_3420_count_non_decreasing_subarrays_after_k_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1}.
 * Problem: Count Non-Decreasing Subarrays After K Operations - https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1Test {

    private final Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1 solution = new Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,3,1,2,4,4], k = 7
        // Output: 17
        int[] nums = new int[]{6, 3, 1, 2, 4, 4};
        int k = 7;
        long expected = 17L;

        long actual = solution.countNonDecreasingSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,3,1,3,6], k = 4
        // Output: 12
        int[] nums = new int[]{6, 3, 1, 3, 6};
        int k = 4;
        long expected = 12L;

        long actual = solution.countNonDecreasingSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
