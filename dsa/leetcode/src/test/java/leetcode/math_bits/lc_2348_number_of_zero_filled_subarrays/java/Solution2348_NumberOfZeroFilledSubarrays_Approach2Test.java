package leetcode.math_bits.lc_2348_number_of_zero_filled_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2348_NumberOfZeroFilledSubarrays_Approach2}.
 * Problem: Number of Zero-Filled Subarrays - https://leetcode.com/problems/number-of-zero-filled-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2348_NumberOfZeroFilledSubarrays_Approach2Test {

    private final Solution2348_NumberOfZeroFilledSubarrays_Approach2 solution = new Solution2348_NumberOfZeroFilledSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,0,0,2,0,0,4]
        // Output: 6
        int[] nums = new int[]{1, 3, 0, 0, 2, 0, 0, 4};
        long expected = 6L;

        long actual = solution.zeroFilledSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0,2,0,0]
        // Output: 9
        int[] nums = new int[]{0, 0, 0, 2, 0, 0};
        long expected = 9L;

        long actual = solution.zeroFilledSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,10,2019]
        // Output: 0
        int[] nums = new int[]{2, 10, 2019};
        long expected = 0L;

        long actual = solution.zeroFilledSubarray(nums);

        assertEquals(expected, actual);
    }
}
