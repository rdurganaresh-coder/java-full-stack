package leetcode.math_bits.lc_3574_maximize_subarray_gcd_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3574_MaximizeSubarrayGcdScore_Approach3}.
 * Problem: Maximize Subarray GCD Score - https://leetcode.com/problems/maximize-subarray-gcd-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3574_MaximizeSubarrayGcdScore_Approach3Test {

    private final Solution3574_MaximizeSubarrayGcdScore_Approach3 solution = new Solution3574_MaximizeSubarrayGcdScore_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4], k = 1
        // Output: 8
        int[] nums = new int[]{2, 4};
        int k = 1;
        long expected = 8L;

        long actual = solution.maxGCDScore(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,5,7], k = 2
        // Output: 14
        int[] nums = new int[]{3, 5, 7};
        int k = 2;
        long expected = 14L;

        long actual = solution.maxGCDScore(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,5,5], k = 1
        // Output: 15
        int[] nums = new int[]{5, 5, 5};
        int k = 1;
        long expected = 15L;

        long actual = solution.maxGCDScore(nums, k);

        assertEquals(expected, actual);
    }
}
