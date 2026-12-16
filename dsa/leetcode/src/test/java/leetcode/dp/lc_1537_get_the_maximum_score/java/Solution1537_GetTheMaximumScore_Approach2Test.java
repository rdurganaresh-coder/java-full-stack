package leetcode.dp.lc_1537_get_the_maximum_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1537_GetTheMaximumScore_Approach2}.
 * Problem: Get the Maximum Score - https://leetcode.com/problems/get-the-maximum-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1537_GetTheMaximumScore_Approach2Test {

    private final Solution1537_GetTheMaximumScore_Approach2 solution = new Solution1537_GetTheMaximumScore_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,4,5,8,10], nums2 = [4,6,8,9]
        // Output: 30
        int[] nums1 = new int[]{2, 4, 5, 8, 10};
        int[] nums2 = new int[]{4, 6, 8, 9};
        int expected = 30;

        int actual = solution.maxSum(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,3,5,7,9], nums2 = [3,5,100]
        // Output: 109
        int[] nums1 = new int[]{1, 3, 5, 7, 9};
        int[] nums2 = new int[]{3, 5, 100};
        int expected = 109;

        int actual = solution.maxSum(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,2,3,4,5], nums2 = [6,7,8,9,10]
        // Output: 40
        int[] nums1 = new int[]{1, 2, 3, 4, 5};
        int[] nums2 = new int[]{6, 7, 8, 9, 10};
        int expected = 40;

        int actual = solution.maxSum(nums1, nums2);

        assertEquals(expected, actual);
    }
}
