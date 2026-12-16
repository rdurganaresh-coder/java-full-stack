package leetcode.dp.lc_1879_minimum_xor_sum_of_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1879_MinimumXorSumOfTwoArrays}.
 * Problem: Minimum XOR Sum of Two Arrays - https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1879_MinimumXorSumOfTwoArraysTest {

    private final Solution1879_MinimumXorSumOfTwoArrays solution = new Solution1879_MinimumXorSumOfTwoArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2], nums2 = [2,3]
        // Output: 2
        int[] nums1 = new int[]{1, 2};
        int[] nums2 = new int[]{2, 3};
        int expected = 2;

        int actual = solution.minimumXORSum(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,0,3], nums2 = [5,3,4]
        // Output: 8
        int[] nums1 = new int[]{1, 0, 3};
        int[] nums2 = new int[]{5, 3, 4};
        int expected = 8;

        int actual = solution.minimumXORSum(nums1, nums2);

        assertEquals(expected, actual);
    }
}
