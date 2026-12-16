package leetcode.arrays.lc_3164_find_the_number_of_good_pairs_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3164_FindTheNumberOfGoodPairsIi}.
 * Problem: Find the Number of Good Pairs II - https://leetcode.com/problems/find-the-number-of-good-pairs-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3164_FindTheNumberOfGoodPairsIiTest {

    private final Solution3164_FindTheNumberOfGoodPairsIi solution = new Solution3164_FindTheNumberOfGoodPairsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,3,4], nums2 = [1,3,4], k = 1
        // Output: 5
        int[] nums1 = new int[]{1, 3, 4};
        int[] nums2 = new int[]{1, 3, 4};
        int k = 1;
        long expected = 5L;

        long actual = solution.numberOfPairs(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2,4,12], nums2 = [2,4], k = 3
        // Output: 2
        int[] nums1 = new int[]{1, 2, 4, 12};
        int[] nums2 = new int[]{2, 4};
        int k = 3;
        long expected = 2L;

        long actual = solution.numberOfPairs(nums1, nums2, k);

        assertEquals(expected, actual);
    }
}
