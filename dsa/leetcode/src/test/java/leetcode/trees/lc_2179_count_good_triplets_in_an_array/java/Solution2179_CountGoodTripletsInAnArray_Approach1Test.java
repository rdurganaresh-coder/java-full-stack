package leetcode.trees.lc_2179_count_good_triplets_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2179_CountGoodTripletsInAnArray_Approach1}.
 * Problem: Count Good Triplets in an Array - https://leetcode.com/problems/count-good-triplets-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2179_CountGoodTripletsInAnArray_Approach1Test {

    private final Solution2179_CountGoodTripletsInAnArray_Approach1 solution = new Solution2179_CountGoodTripletsInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,0,1,3], nums2 = [0,1,2,3]
        // Output: 1
        int[] nums1 = new int[]{2, 0, 1, 3};
        int[] nums2 = new int[]{0, 1, 2, 3};
        long expected = 1L;

        long actual = solution.goodTriplets(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [4,0,1,3,2], nums2 = [4,1,0,2,3]
        // Output: 4
        int[] nums1 = new int[]{4, 0, 1, 3, 2};
        int[] nums2 = new int[]{4, 1, 0, 2, 3};
        long expected = 4L;

        long actual = solution.goodTriplets(nums1, nums2);

        assertEquals(expected, actual);
    }
}
