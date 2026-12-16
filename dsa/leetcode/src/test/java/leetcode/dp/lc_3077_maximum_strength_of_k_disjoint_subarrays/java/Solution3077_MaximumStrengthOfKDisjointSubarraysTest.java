package leetcode.dp.lc_3077_maximum_strength_of_k_disjoint_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3077_MaximumStrengthOfKDisjointSubarrays}.
 * Problem: Maximum Strength of K Disjoint Subarrays - https://leetcode.com/problems/maximum-strength-of-k-disjoint-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3077_MaximumStrengthOfKDisjointSubarraysTest {

    private final Solution3077_MaximumStrengthOfKDisjointSubarrays solution = new Solution3077_MaximumStrengthOfKDisjointSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,-1,2], k = 3
        // Output: 22
        int[] nums = new int[]{1, 2, 3, -1, 2};
        int k = 3;
        long expected = 22L;

        long actual = solution.maximumStrength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [12,-2,-2,-2,-2], k = 5
        // Output: 64
        int[] nums = new int[]{12, -2, -2, -2, -2};
        int k = 5;
        long expected = 64L;

        long actual = solution.maximumStrength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,-2,-3], k = 1
        // Output: -1
        int[] nums = new int[]{-1, -2, -3};
        int k = 1;
        long expected = -1L;

        long actual = solution.maximumStrength(nums, k);

        assertEquals(expected, actual);
    }
}
