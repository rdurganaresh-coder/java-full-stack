package leetcode.two_pointers.lc_3097_shortest_subarray_with_or_at_least_k_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1}.
 * Problem: Shortest Subarray With OR at Least K II - https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1Test {

    private final Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1 solution = new Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 2
        // Output: 1
        int[] nums = new int[]{1, 2, 3};
        int k = 2;
        int expected = 1;

        int actual = solution.minimumSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,8], k = 10
        // Output: 3
        int[] nums = new int[]{2, 1, 8};
        int k = 10;
        int expected = 3;

        int actual = solution.minimumSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2], k = 0
        // Output: 1
        int[] nums = new int[]{1, 2};
        int k = 0;
        int expected = 1;

        int actual = solution.minimumSubarrayLength(nums, k);

        assertEquals(expected, actual);
    }
}
