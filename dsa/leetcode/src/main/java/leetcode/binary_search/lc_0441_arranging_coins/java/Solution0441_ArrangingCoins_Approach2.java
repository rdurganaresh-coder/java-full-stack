package leetcode.binary_search.lc_0441_arranging_coins.java;

// Problem: Arranging Coins
// Approach 2/3: Arranging Coins | 2 Approaches (Binary Search & Math) | 💯% Efficient Java/C++ Solution
// Source: https://leetcode.com/problems/arranging-coins/

import java.util.*;

// O(logn) with Binary Search...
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
public class Solution0441_ArrangingCoins_Approach2 {
    public int arrangeCoins(int n) {
        int l = 0 , h = n;
        while(l <= h) {
            long mid = l + (h - l) / 2;
            if (n >= (mid * (mid + 1) / 2)) l = (int)mid + 1;
            else h = (int)mid - 1;
        }
        return l - 1;
    }
}

// O(1) Solution with Math...
class Solution {
    public int arrangeCoins(int n) {
        return (int)Math.floor(-0.5 + Math.sqrt(2L * n + 0.25));
    }
}
