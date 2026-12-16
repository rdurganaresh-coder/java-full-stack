package leetcode.dp.lc_0801_minimum_swaps_to_make_sequences_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0801_MinimumSwapsToMakeSequencesIncreasing}.
 * Problem: Minimum Swaps To Make Sequences Increasing - https://leetcode.com/problems/minimum-swaps-to-make-sequences-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0801_MinimumSwapsToMakeSequencesIncreasingTest {

    private final Solution0801_MinimumSwapsToMakeSequencesIncreasing solution = new Solution0801_MinimumSwapsToMakeSequencesIncreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,3,5,4], nums2 = [1,2,3,7]
        // Output: 1
        int[] A = new int[]{1, 3, 5, 4};
        int[] B = new int[]{1, 2, 3, 7};
        int expected = 1;

        int actual = solution.minSwap(A, B);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [0,3,5,8,9], nums2 = [2,1,4,6,9]
        // Output: 1
        int[] A = new int[]{0, 3, 5, 8, 9};
        int[] B = new int[]{2, 1, 4, 6, 9};
        int expected = 1;

        int actual = solution.minSwap(A, B);

        assertEquals(expected, actual);
    }
}
