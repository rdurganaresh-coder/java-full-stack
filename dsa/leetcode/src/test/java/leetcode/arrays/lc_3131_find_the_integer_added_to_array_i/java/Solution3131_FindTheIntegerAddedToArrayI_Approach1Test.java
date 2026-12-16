package leetcode.arrays.lc_3131_find_the_integer_added_to_array_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3131_FindTheIntegerAddedToArrayI_Approach1}.
 * Problem: Find the Integer Added to Array I - https://leetcode.com/problems/find-the-integer-added-to-array-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3131_FindTheIntegerAddedToArrayI_Approach1Test {

    private final Solution3131_FindTheIntegerAddedToArrayI_Approach1 solution = new Solution3131_FindTheIntegerAddedToArrayI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,6,4], nums2 = [9,7,5]
        // Output: 3
        int[] nums1 = new int[]{2, 6, 4};
        int[] nums2 = new int[]{9, 7, 5};
        int expected = 3;

        int actual = solution.addedInteger(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [10], nums2 = [5]
        // Output: -5
        int[] nums1 = new int[]{10};
        int[] nums2 = new int[]{5};
        int expected = -5;

        int actual = solution.addedInteger(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,1,1,1], nums2 = [1,1,1,1]
        // Output: 0
        int[] nums1 = new int[]{1, 1, 1, 1};
        int[] nums2 = new int[]{1, 1, 1, 1};
        int expected = 0;

        int actual = solution.addedInteger(nums1, nums2);

        assertEquals(expected, actual);
    }
}
