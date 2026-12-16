package leetcode.heaps.lc_0373_find_k_pairs_with_smallest_sums.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0373_FindKPairsWithSmallestSums}.
 * Problem: Find K Pairs with Smallest Sums - https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0373_FindKPairsWithSmallestSumsTest {

    private final Solution0373_FindKPairsWithSmallestSums solution = new Solution0373_FindKPairsWithSmallestSums();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,7,11], nums2 = [2,4,6], k = 3
        // Output: [[1,2],[1,4],[1,6]]
        int[] nums1 = new int[]{1, 7, 11};
        int[] nums2 = new int[]{2, 4, 6};
        int k = 3;
        List<List<Integer>> expected = List.of(List.of(1, 2), List.of(1, 4), List.of(1, 6));

        List<List<Integer>> actual = solution.kSmallestPairs(nums1, nums2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,1,2], nums2 = [1,2,3], k = 2
        // Output: [[1,1],[1,1]]
        int[] nums1 = new int[]{1, 1, 2};
        int[] nums2 = new int[]{1, 2, 3};
        int k = 2;
        List<List<Integer>> expected = List.of(List.of(1, 1), List.of(1, 1));

        List<List<Integer>> actual = solution.kSmallestPairs(nums1, nums2, k);

        assertEquals(expected, actual);
    }
}
