package leetcode.arrays.lc_1775_equal_sum_arrays_with_minimum_number_of_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1775_EqualSumArraysWithMinimumNumberOfOperations}.
 * Problem: Equal Sum Arrays With Minimum Number of Operations - https://leetcode.com/problems/equal-sum-arrays-with-minimum-number-of-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1775_EqualSumArraysWithMinimumNumberOfOperationsTest {

    private final Solution1775_EqualSumArraysWithMinimumNumberOfOperations solution = new Solution1775_EqualSumArraysWithMinimumNumberOfOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3,4,5,6], nums2 = [1,1,2,2,2,2]
        // Output: 3
        int[] nums1 = new int[]{1, 2, 3, 4, 5, 6};
        int[] nums2 = new int[]{1, 1, 2, 2, 2, 2};
        int expected = 3;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,1,1,1,1,1,1], nums2 = [6]
        // Output: -1
        int[] nums1 = new int[]{1, 1, 1, 1, 1, 1, 1};
        int[] nums2 = new int[]{6};
        int expected = -1;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [6,6], nums2 = [1]
        // Output: 3
        int[] nums1 = new int[]{6, 6};
        int[] nums2 = new int[]{1};
        int expected = 3;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }
}
