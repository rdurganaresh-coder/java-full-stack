package leetcode.binary_search.lc_1818_minimum_absolute_sum_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1818_MinimumAbsoluteSumDifference}.
 * Problem: Minimum Absolute Sum Difference - https://leetcode.com/problems/minimum-absolute-sum-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1818_MinimumAbsoluteSumDifferenceTest {

    private final Solution1818_MinimumAbsoluteSumDifference solution = new Solution1818_MinimumAbsoluteSumDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,7,5], nums2 = [2,3,5]
        // Output: 3
        int[] nums1 = new int[]{1, 7, 5};
        int[] nums2 = new int[]{2, 3, 5};
        int expected = 3;

        int actual = solution.minAbsoluteSumDiff(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,4,6,8,10], nums2 = [2,4,6,8,10]
        // Output: 0
        int[] nums1 = new int[]{2, 4, 6, 8, 10};
        int[] nums2 = new int[]{2, 4, 6, 8, 10};
        int expected = 0;

        int actual = solution.minAbsoluteSumDiff(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,10,4,4,2,7], nums2 = [9,3,5,1,7,4]
        // Output: 20
        int[] nums1 = new int[]{1, 10, 4, 4, 2, 7};
        int[] nums2 = new int[]{9, 3, 5, 1, 7, 4};
        int expected = 20;

        int actual = solution.minAbsoluteSumDiff(nums1, nums2);

        assertEquals(expected, actual);
    }
}
