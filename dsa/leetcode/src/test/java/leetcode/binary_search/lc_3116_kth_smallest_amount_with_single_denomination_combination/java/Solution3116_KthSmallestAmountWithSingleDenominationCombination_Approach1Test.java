package leetcode.binary_search.lc_3116_kth_smallest_amount_with_single_denomination_combination.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1}.
 * Problem: Kth Smallest Amount With Single Denomination Combination - https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1Test {

    private final Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1 solution = new Solution3116_KthSmallestAmountWithSingleDenominationCombination_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [3,6,9], k = 3
        // Output: 9
        int[] coins = new int[]{3, 6, 9};
        int k = 3;
        long expected = 9L;

        long actual = solution.findKthSmallest(coins, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [5,2], k = 7
        // Output: 12
        int[] coins = new int[]{5, 2};
        int k = 7;
        long expected = 12L;

        long actual = solution.findKthSmallest(coins, k);

        assertEquals(expected, actual);
    }
}
