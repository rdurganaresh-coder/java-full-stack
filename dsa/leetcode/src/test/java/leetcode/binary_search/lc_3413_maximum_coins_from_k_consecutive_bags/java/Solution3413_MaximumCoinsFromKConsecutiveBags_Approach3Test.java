package leetcode.binary_search.lc_3413_maximum_coins_from_k_consecutive_bags.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3}.
 * Problem: Maximum Coins From K Consecutive Bags - https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3Test {

    private final Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3 solution = new Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [[8,10,1],[1,3,2],[5,6,4]], k = 4
        // Output: 10
        int[][] coins = new int[][]{{8, 10, 1}, {1, 3, 2}, {5, 6, 4}};
        int k = 4;
        long expected = 10L;

        long actual = solution.maximumCoins(coins, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [[1,10,3]], k = 2
        // Output: 6
        int[][] coins = new int[][]{{1, 10, 3}};
        int k = 2;
        long expected = 6L;

        long actual = solution.maximumCoins(coins, k);

        assertEquals(expected, actual);
    }
}
