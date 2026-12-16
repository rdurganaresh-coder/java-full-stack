package leetcode.dp.lc_0518_coin_change_ii.java;

// Problem: Coin Change II
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/coin-change-ii/

import java.util.*;

// Dynammic Programming - Tabulation
// Time Complexity (n * amount) | Space Complexity (amount) where n is the length of coins
/**
 * [PROBLEM STATEMENT]
 * #518 - Coin Change II (Medium)
 *
 * You are given an integer array coins representing coins of different denominations and an integer amount
 * representing a total amount of money.
 *
 * Return the number of combinations that make up that amount. If that amount of money cannot be made up by
 * any combination of the coins, return 0.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * The final answer is guaranteed to fit into a signed 32-bit integer.
 *
 * Example 1:
 *
 * Input: amount = 5, coins = [1,2,5]
 * Output: 4
 * Explanation: there are four ways to make up the amount:
 * 5=5
 * 5=2+2+1
 * 5=2+1+1+1
 * 5=1+1+1+1+1
 *
 * Example 2:
 *
 * Input: amount = 3, coins = [2]
 * Output: 0
 * Explanation: the amount of 3 cannot be made up just with coins of 2.
 *
 * Example 3:
 *
 * Input: amount = 10, coins = [10]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= coins.length <= 300
 *
 * - 1 <= coins[i] <= 5000
 *
 * - All the values of coins are unique.
 *
 * - 0 <= amount <= 5000
 */
public class Solution0518_CoinChangeIi_Approach3 {

    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];

        // if amount is 0, there is only 1 way of making change (no money)
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = 1; i <= amount; i++) {
                if (coin <= i) {
                    dp[i] += dp[i - coin];
                }
            }
        }

        return dp[amount];
    }
}
