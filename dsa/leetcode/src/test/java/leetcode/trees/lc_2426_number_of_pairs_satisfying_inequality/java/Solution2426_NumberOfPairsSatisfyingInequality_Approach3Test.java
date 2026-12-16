package leetcode.trees.lc_2426_number_of_pairs_satisfying_inequality.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2426_NumberOfPairsSatisfyingInequality_Approach3}.
 * Problem: Number of Pairs Satisfying Inequality - https://leetcode.com/problems/number-of-pairs-satisfying-inequality/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2426_NumberOfPairsSatisfyingInequality_Approach3Test {

    private final Solution2426_NumberOfPairsSatisfyingInequality_Approach3 solution = new Solution2426_NumberOfPairsSatisfyingInequality_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
        // Output: 3
        int[] nums1 = new int[]{3, 2, 5};
        int[] nums2 = new int[]{2, 2, 1};
        int diff = 1;
        long expected = 3L;

        long actual = solution.numberOfPairs(nums1, nums2, diff);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,-1], nums2 = [-2,2], diff = -1
        // Output: 0
        int[] nums1 = new int[]{3, -1};
        int[] nums2 = new int[]{-2, 2};
        int diff = -1;
        long expected = 0L;

        long actual = solution.numberOfPairs(nums1, nums2, diff);

        assertEquals(expected, actual);
    }
}
