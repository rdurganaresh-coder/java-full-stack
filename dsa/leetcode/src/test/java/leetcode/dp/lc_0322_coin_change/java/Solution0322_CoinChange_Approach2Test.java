package leetcode.dp.lc_0322_coin_change.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0322_CoinChange_Approach2}.
 * Problem: Coin Change - https://leetcode.com/problems/coin-change/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0322_CoinChange_Approach2Test {

    private final Solution0322_CoinChange_Approach2 solution = new Solution0322_CoinChange_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [1,2,5], amount = 11
        // Output: 3
        int[] coins = new int[]{1, 2, 5};
        int amount = 11;
        int expected = 3;

        int actual = solution.coinChange(coins, amount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [2], amount = 3
        // Output: -1
        int[] coins = new int[]{2};
        int amount = 3;
        int expected = -1;

        int actual = solution.coinChange(coins, amount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  coins = [1], amount = 0
        // Output: 0
        int[] coins = new int[]{1};
        int amount = 0;
        int expected = 0;

        int actual = solution.coinChange(coins, amount);

        assertEquals(expected, actual);
    }
}
