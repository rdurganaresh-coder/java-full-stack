package leetcode.stacks_queues.lc_3589_count_prime_gap_balanced_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3589_CountPrimeGapBalancedSubarrays_Approach2}.
 * Problem: Count Prime-Gap Balanced Subarrays - https://leetcode.com/problems/count-prime-gap-balanced-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3589_CountPrimeGapBalancedSubarrays_Approach2Test {

    private final Solution3589_CountPrimeGapBalancedSubarrays_Approach2 solution = new Solution3589_CountPrimeGapBalancedSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 1
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int k = 1;
        int expected = 2;

        int actual = solution.primeSubarray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,5,7], k = 3
        // Output: 4
        int[] nums = new int[]{2, 3, 5, 7};
        int k = 3;
        int expected = 4;

        int actual = solution.primeSubarray(nums, k);

        assertEquals(expected, actual);
    }
}
