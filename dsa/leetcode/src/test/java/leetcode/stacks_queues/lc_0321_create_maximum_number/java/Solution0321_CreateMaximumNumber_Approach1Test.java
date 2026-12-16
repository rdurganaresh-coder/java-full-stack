package leetcode.stacks_queues.lc_0321_create_maximum_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0321_CreateMaximumNumber_Approach1}.
 * Problem: Create Maximum Number - https://leetcode.com/problems/create-maximum-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0321_CreateMaximumNumber_Approach1Test {

    private final Solution0321_CreateMaximumNumber_Approach1 solution = new Solution0321_CreateMaximumNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [3,4,6,5], nums2 = [9,1,2,5,8,3], k = 5
        // Output: [9,8,6,5,3]
        int[] nums1 = new int[]{3, 4, 6, 5};
        int[] nums2 = new int[]{9, 1, 2, 5, 8, 3};
        int k = 5;
        int[] expected = new int[]{9, 8, 6, 5, 3};

        int[] actual = solution.maxNumber(nums1, nums2, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [6,7], nums2 = [6,0,4], k = 5
        // Output: [6,7,6,0,4]
        int[] nums1 = new int[]{6, 7};
        int[] nums2 = new int[]{6, 0, 4};
        int k = 5;
        int[] expected = new int[]{6, 7, 6, 0, 4};

        int[] actual = solution.maxNumber(nums1, nums2, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [3,9], nums2 = [8,9], k = 3
        // Output: [9,8,9]
        int[] nums1 = new int[]{3, 9};
        int[] nums2 = new int[]{8, 9};
        int k = 3;
        int[] expected = new int[]{9, 8, 9};

        int[] actual = solution.maxNumber(nums1, nums2, k);

        assertArrayEquals(expected, actual);
    }
}
