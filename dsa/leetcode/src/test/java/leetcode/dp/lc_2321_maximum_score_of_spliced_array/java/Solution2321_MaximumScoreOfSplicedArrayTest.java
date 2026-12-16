package leetcode.dp.lc_2321_maximum_score_of_spliced_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2321_MaximumScoreOfSplicedArray}.
 * Problem: Maximum Score Of Spliced Array - https://leetcode.com/problems/maximum-score-of-spliced-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2321_MaximumScoreOfSplicedArrayTest {

    private final Solution2321_MaximumScoreOfSplicedArray solution = new Solution2321_MaximumScoreOfSplicedArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [60,60,60], nums2 = [10,90,10]
        // Output: 210
        int[] nums1 = new int[]{60, 60, 60};
        int[] nums2 = new int[]{10, 90, 10};
        int expected = 210;

        int actual = solution.maximumsSplicedArray(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [20,40,20,70,30], nums2 = [50,20,50,40,20]
        // Output: 220
        int[] nums1 = new int[]{20, 40, 20, 70, 30};
        int[] nums2 = new int[]{50, 20, 50, 40, 20};
        int expected = 220;

        int actual = solution.maximumsSplicedArray(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [7,11,13], nums2 = [1,1,1]
        // Output: 31
        int[] nums1 = new int[]{7, 11, 13};
        int[] nums2 = new int[]{1, 1, 1};
        int expected = 31;

        int actual = solution.maximumsSplicedArray(nums1, nums2);

        assertEquals(expected, actual);
    }
}
