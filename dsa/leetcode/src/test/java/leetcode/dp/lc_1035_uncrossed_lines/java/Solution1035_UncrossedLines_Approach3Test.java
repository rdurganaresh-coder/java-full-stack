package leetcode.dp.lc_1035_uncrossed_lines.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1035_UncrossedLines_Approach3}.
 * Problem: Uncrossed Lines - https://leetcode.com/problems/uncrossed-lines/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1035_UncrossedLines_Approach3Test {

    private final Solution1035_UncrossedLines_Approach3 solution = new Solution1035_UncrossedLines_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,4,2], nums2 = [1,2,4]
        // Output: 2
        int[] nums1 = new int[]{1, 4, 2};
        int[] nums2 = new int[]{1, 2, 4};
        int expected = 2;

        int actual = solution.maxUncrossedLines(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,5,1,2,5], nums2 = [10,5,2,1,5,2]
        // Output: 3
        int[] nums1 = new int[]{2, 5, 1, 2, 5};
        int[] nums2 = new int[]{10, 5, 2, 1, 5, 2};
        int expected = 3;

        int actual = solution.maxUncrossedLines(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,3,7,1,7,5], nums2 = [1,9,2,5,1]
        // Output: 2
        int[] nums1 = new int[]{1, 3, 7, 1, 7, 5};
        int[] nums2 = new int[]{1, 9, 2, 5, 1};
        int expected = 2;

        int actual = solution.maxUncrossedLines(nums1, nums2);

        assertEquals(expected, actual);
    }
}
