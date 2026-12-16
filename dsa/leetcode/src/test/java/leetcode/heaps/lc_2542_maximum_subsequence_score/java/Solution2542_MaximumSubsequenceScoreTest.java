package leetcode.heaps.lc_2542_maximum_subsequence_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2542_MaximumSubsequenceScore}.
 * Problem: Maximum Subsequence Score - https://leetcode.com/problems/maximum-subsequence-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2542_MaximumSubsequenceScoreTest {

    private final Solution2542_MaximumSubsequenceScore solution = new Solution2542_MaximumSubsequenceScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,3,3,2], nums2 = [2,1,3,4], k = 3
        // Output: 12
        int[] nums1 = new int[]{1, 3, 3, 2};
        int[] nums2 = new int[]{2, 1, 3, 4};
        int k = 3;
        long expected = 12L;

        long actual = solution.maxScore(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [4,2,3,1,1], nums2 = [7,5,10,9,6], k = 1
        // Output: 30
        int[] nums1 = new int[]{4, 2, 3, 1, 1};
        int[] nums2 = new int[]{7, 5, 10, 9, 6};
        int k = 1;
        long expected = 30L;

        long actual = solution.maxScore(nums1, nums2, k);

        assertEquals(expected, actual);
    }
}
