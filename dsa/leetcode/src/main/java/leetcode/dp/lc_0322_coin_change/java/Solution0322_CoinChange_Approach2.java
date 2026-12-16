package leetcode.dp.lc_0322_coin_change.java;

// Problem: Coin Change
// Approach 2/3: 【Video】Keep minimum number of coins to make up each amount
// Source: https://leetcode.com/problems/coin-change/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #322 - Coin Change (Medium)
 *
 * You are given an integer array coins representing coins of different denominations and an integer amount
 * representing a total amount of money.
 *
 * Return the fewest number of coins that you need to make up that amount. If that amount of money cannot be
 * made up by any combination of the coins, return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * Example 1:
 *
 * Input: coins = [1,2,5], amount = 11
 * Output: 3
 * Explanation: 11 = 5 + 5 + 1
 *
 * Example 2:
 *
 * Input: coins = [2], amount = 3
 * Output: -1
 *
 * Example 3:
 *
 * Input: coins = [1], amount = 0
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= coins.length <= 12
 *
 * - 1 <= coins[i] <= 2^31 - 1
 *
 * - 0 <= amount <= 10^4
 */
public class Solution0322_CoinChange_Approach2 {
    public int coinChange(int[] coins, int amount) {
        int[] minCoins = new int[amount + 1];
        Arrays.fill(minCoins, amount + 1);
        minCoins[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (i - coins[j] >= 0) {
                    minCoins[i] = Math.min(minCoins[i], 1 + minCoins[i - coins[j]]);
                }
            }
        }

        return minCoins[amount] != amount + 1 ? minCoins[amount] : -1;        
    }
}
