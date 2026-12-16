package leetcode.binary_search.lc_0719_find_k_th_smallest_pair_distance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0719_FindKThSmallestPairDistance_Approach3}.
 * Problem: Find K-th Smallest Pair Distance - https://leetcode.com/problems/find-k-th-smallest-pair-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0719_FindKThSmallestPairDistance_Approach3Test {

    private final Solution0719_FindKThSmallestPairDistance_Approach3 solution = new Solution0719_FindKThSmallestPairDistance_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1], k = 1
        // Output: 0
        int[] nums = new int[]{1, 3, 1};
        int k = 1;
        int expected = 0;

        int actual = solution.smallestDistancePair(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1], k = 2
        // Output: 0
        int[] nums = new int[]{1, 1, 1};
        int k = 2;
        int expected = 0;

        int actual = solution.smallestDistancePair(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,6,1], k = 3
        // Output: 5
        int[] nums = new int[]{1, 6, 1};
        int k = 3;
        int expected = 5;

        int actual = solution.smallestDistancePair(nums, k);

        assertEquals(expected, actual);
    }
}
