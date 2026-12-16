package leetcode.binary_search.lc_0441_arranging_coins.java;

// Problem: Arranging Coins
// Approach 1/3: Beats 100%✅| Binary Search | JAVA/C++/Python/JS | Easy and Beginner's Friendly 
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
public class Solution0441_ArrangingCoins_Approach1 {
    public int arrangeCoins(int n) {
        long left = 1, right = n;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long coins_needed = mid * (mid + 1) / 2;
            if (coins_needed == n) return (int) mid;
            else if (coins_needed < n) left = mid + 1;
            else right = mid - 1;
        }
        return (int) right;
    }
}
