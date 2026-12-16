package leetcode.dp.lc_0790_domino_and_tromino_tiling.java;

// Problem: Domino and Tromino Tiling
// Approach 1/2: Recursion/Tabulation/Math [Bonus O(1) at end] | ✅With Images | Hashmap [C++/Python/Java]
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
public class Solution0790_DominoAndTrominoTiling_Approach1 {
    final long mod = 1000000007;

    public int numTilings(int n) {
        return (int)dominoes(0, n, false);
    }

    private long dominoes(int i, int n, boolean possible) {
        if (i == n) return possible ? 0 : 1;
        if (i > n) return 0;

        if (possible) {
            return (dominoes(i + 1, n, false) + dominoes(i + 1, n, true)) % mod;
        }

        return (dominoes(i + 1, n, false)
              + dominoes(i + 2, n, false)
              + 2 * dominoes(i + 2, n, true)) % mod;
    }
}
