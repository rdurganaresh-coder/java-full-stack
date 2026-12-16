package leetcode.arrays.lc_2934_minimum_operations_to_maximize_last_elements_in_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2934_MinimumOperationsToMaximizeLastElementsInArrays}.
 * Problem: Minimum Operations to Maximize Last Elements in Arrays - https://leetcode.com/problems/minimum-operations-to-maximize-last-elements-in-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2934_MinimumOperationsToMaximizeLastElementsInArraysTest {

    private final Solution2934_MinimumOperationsToMaximizeLastElementsInArrays solution = new Solution2934_MinimumOperationsToMaximizeLastElementsInArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,7], nums2 = [4,5,3]
        // Output: 1
        int[] nums1 = new int[]{1, 2, 7};
        int[] nums2 = new int[]{4, 5, 3};
        int expected = 1;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,3,4,5,9], nums2 = [8,8,4,4,4]
        // Output: 2
        int[] nums1 = new int[]{2, 3, 4, 5, 9};
        int[] nums2 = new int[]{8, 8, 4, 4, 4};
        int expected = 2;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,5,4], nums2 = [2,5,3]
        // Output: -1
        int[] nums1 = new int[]{1, 5, 4};
        int[] nums2 = new int[]{2, 5, 3};
        int expected = -1;

        int actual = solution.minOperations(nums1, nums2);

        assertEquals(expected, actual);
    }
}
