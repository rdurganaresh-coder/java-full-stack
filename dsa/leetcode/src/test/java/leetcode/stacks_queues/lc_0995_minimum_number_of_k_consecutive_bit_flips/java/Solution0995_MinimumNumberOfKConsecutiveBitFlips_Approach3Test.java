package leetcode.stacks_queues.lc_0995_minimum_number_of_k_consecutive_bit_flips.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3}.
 * Problem: Minimum Number of K Consecutive Bit Flips - https://leetcode.com/problems/minimum-number-of-k-consecutive-bit-flips/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3Test {

    private final Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3 solution = new Solution0995_MinimumNumberOfKConsecutiveBitFlips_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,0], k = 1
        // Output: 2
        int[] nums = new int[]{0, 1, 0};
        int k = 1;
        int expected = 2;

        int actual = solution.minKBitFlips(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,0], k = 2
        // Output: -1
        int[] nums = new int[]{1, 1, 0};
        int k = 2;
        int expected = -1;

        int actual = solution.minKBitFlips(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,0,0,1,0,1,1,0], k = 3
        // Output: 3
        int[] nums = new int[]{0, 0, 0, 1, 0, 1, 1, 0};
        int k = 3;
        int expected = 3;

        int actual = solution.minKBitFlips(nums, k);

        assertEquals(expected, actual);
    }
}
