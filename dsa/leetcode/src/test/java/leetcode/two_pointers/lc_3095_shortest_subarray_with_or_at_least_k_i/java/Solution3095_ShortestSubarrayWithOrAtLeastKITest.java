package leetcode.two_pointers.lc_3095_shortest_subarray_with_or_at_least_k_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3095_ShortestSubarrayWithOrAtLeastKI}.
 * Problem: Shortest Subarray With OR at Least K I - https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3095_ShortestSubarrayWithOrAtLeastKITest {

    private final Solution3095_ShortestSubarrayWithOrAtLeastKI solution = new Solution3095_ShortestSubarrayWithOrAtLeastKI();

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
