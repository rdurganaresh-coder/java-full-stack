package leetcode.binary_search.lc_0441_arranging_coins.java;

// Problem: Arranging Coins
// Approach 3/3: Cpp / Java || 🫅Math || 👍100% beats || easy to understand 
// Source: https://leetcode.com/problems/arranging-coins/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #441 - Arranging Coins (Easy)
 *
 * You have n coins and you want to build a staircase with these coins. The staircase consists of k rows
 * where the i^th row has exactly i coins. The last row of the staircase may be incomplete.
 *
 * Given the integer n, return the number of complete rows of the staircase you will build.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 2
 * Explanation: Because the 3^rd row is incomplete, we return 2.
 *
 * Example 2:
 *
 * Input: n = 8
 * Output: 3
 * Explanation: Because the 4^th row is incomplete, we return 3.
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0441_ArrangingCoins_Approach3 {
    public int arrangeCoins(int n) {
        for (long i = 1; ; i++) {
            long sum = (i * (i + 1)) / 2;
            if (sum > n) return (int)(i - 1);
            if (sum == n) return (int)i;
        }
    }
}
