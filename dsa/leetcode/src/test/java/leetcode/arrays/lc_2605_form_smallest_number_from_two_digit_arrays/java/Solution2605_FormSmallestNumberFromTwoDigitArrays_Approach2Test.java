package leetcode.arrays.lc_2605_form_smallest_number_from_two_digit_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2}.
 * Problem: Form Smallest Number From Two Digit Arrays - https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2Test {

    private final Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2 solution = new Solution2605_FormSmallestNumberFromTwoDigitArrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,1,3], nums2 = [5,7]
        // Output: 15
        int[] nums1 = new int[]{4, 1, 3};
        int[] nums2 = new int[]{5, 7};
        int expected = 15;

        int actual = solution.minNumber(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,5,2,6], nums2 = [3,1,7]
        // Output: 3
        int[] nums1 = new int[]{3, 5, 2, 6};
        int[] nums2 = new int[]{3, 1, 7};
        int expected = 3;

        int actual = solution.minNumber(nums1, nums2);

        assertEquals(expected, actual);
    }
}
