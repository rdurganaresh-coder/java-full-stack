package leetcode.dp.lc_1458_max_dot_product_of_two_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1458_MaxDotProductOfTwoSubsequences_Approach3}.
 * Problem: Max Dot Product of Two Subsequences - https://leetcode.com/problems/max-dot-product-of-two-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1458_MaxDotProductOfTwoSubsequences_Approach3Test {

    private final Solution1458_MaxDotProductOfTwoSubsequences_Approach3 solution = new Solution1458_MaxDotProductOfTwoSubsequences_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,1,-2,5], nums2 = [3,0,-6]
        // Output: 18
        int[] nums1 = new int[]{2, 1, -2, 5};
        int[] nums2 = new int[]{3, 0, -6};
        int expected = 18;

        int actual = solution.maxDotProduct(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,-2], nums2 = [2,-6,7]
        // Output: 21
        int[] nums1 = new int[]{3, -2};
        int[] nums2 = new int[]{2, -6, 7};
        int expected = 21;

        int actual = solution.maxDotProduct(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [-1,-1], nums2 = [1,1]
        // Output: -1
        int[] nums1 = new int[]{-1, -1};
        int[] nums2 = new int[]{1, 1};
        int expected = -1;

        int actual = solution.maxDotProduct(nums1, nums2);

        assertEquals(expected, actual);
    }
}
