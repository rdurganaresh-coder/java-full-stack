package leetcode.math_bits.lc_2470_number_of_subarrays_with_lcm_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2470_NumberOfSubarraysWithLcmEqualToK}.
 * Problem: Number of Subarrays With LCM Equal to K - https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2470_NumberOfSubarraysWithLcmEqualToKTest {

    private final Solution2470_NumberOfSubarraysWithLcmEqualToK solution = new Solution2470_NumberOfSubarraysWithLcmEqualToK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,6,2,7,1], k = 6
        // Output: 4
        int[] nums = new int[]{3, 6, 2, 7, 1};
        int k = 6;
        int expected = 4;

        int actual = solution.subarrayLCM(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3], k = 2
        // Output: 0
        int[] nums = new int[]{3};
        int k = 2;
        int expected = 0;

        int actual = solution.subarrayLCM(nums, k);

        assertEquals(expected, actual);
    }
}
