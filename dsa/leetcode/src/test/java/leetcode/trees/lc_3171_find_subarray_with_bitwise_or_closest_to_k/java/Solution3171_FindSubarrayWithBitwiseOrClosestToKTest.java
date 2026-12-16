package leetcode.trees.lc_3171_find_subarray_with_bitwise_or_closest_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3171_FindSubarrayWithBitwiseOrClosestToK}.
 * Problem: Find Subarray With Bitwise OR Closest to K - https://leetcode.com/problems/find-subarray-with-bitwise-or-closest-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3171_FindSubarrayWithBitwiseOrClosestToKTest {

    private final Solution3171_FindSubarrayWithBitwiseOrClosestToK solution = new Solution3171_FindSubarrayWithBitwiseOrClosestToK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,4,5], k = 3
        // Output: 0
        int[] nums = new int[]{1, 2, 4, 5};
        int k = 3;
        int expected = 0;

        int actual = solution.minimumDifference(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,1,3], k = 2
        // Output: 1
        int[] nums = new int[]{1, 3, 1, 3};
        int k = 2;
        int expected = 1;

        int actual = solution.minimumDifference(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1], k = 10
        // Output: 9
        int[] nums = new int[]{1};
        int k = 10;
        int expected = 9;

        int actual = solution.minimumDifference(nums, k);

        assertEquals(expected, actual);
    }
}
