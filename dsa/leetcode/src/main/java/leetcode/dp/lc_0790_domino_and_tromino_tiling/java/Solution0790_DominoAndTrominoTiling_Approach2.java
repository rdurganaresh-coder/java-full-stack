package leetcode.dp.lc_0790_domino_and_tromino_tiling.java;

// Problem: Domino and Tromino Tiling
// Approach 2/2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/domino-and-tromino-tiling/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #790 - Domino and Tromino Tiling (Medium)
 *
 * You have two types of tiles: a 2 x 1 domino shape and a tromino shape. You may rotate these shapes.
 *
 * Given an integer n, return the number of ways to tile an 2 x n board. Since the answer may be very large,
 * return it modulo 10^9 + 7.
 *
 * In a tiling, every square must be covered by a tile. Two tilings are different if and only if there are
 * two 4-directionally adjacent cells on the board such that exactly one of the tilings has both squares
 * occupied by a tile.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 5
 * Explanation: The five different ways are shown above.
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution0790_DominoAndTrominoTiling_Approach2 {
    public int numTilings(int n) {
        int MOD = 1_000_000_007;
        if (n <= 1) return 1;
        if (n == 2) return 2;
        if (n == 3) return 5;

        long[] dp = new long[n + 1];
        dp[0] = 1; dp[1] = 1; dp[2] = 2; dp[3] = 5;

        for (int i = 4; i <= n; i++) {
            dp[i] = (2 * dp[i - 1] % MOD + dp[i - 3]) % MOD;
        }

        return (int) dp[n];
    }
}
