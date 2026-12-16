package leetcode.dp.lc_1563_stone_game_v.java;

// Problem: Stone Game V
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/stone-game-v/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1563 - Stone Game V (Hard)
 *
 * There are several stones arranged in a row, and each stone has an associated value which is an integer
 * given in the array stoneValue.
 *
 * In each round of the game, Alice divides the row into two non-empty rows (i.e. left row and right row),
 * then Bob calculates the value of each row which is the sum of the values of all the stones in this row.
 * Bob throws away the row which has the maximum value, and Alice's score increases by the value of the
 * remaining row. If the value of the two rows are equal, Bob lets Alice decide which row will be thrown
 * away. The next round starts with the remaining row.
 *
 * The game ends when there is only one stone remaining. Alice's score is initially zero.
 *
 * Return the maximum score that Alice can obtain.
 *
 * Example 1:
 *
 * Input: stoneValue = [6,2,3,4,5,5]
 * Output: 18
 * Explanation: In the first round, Alice divides the row to [6,2,3], [4,5,5]. The left row has the value 11
 * and the right row has value 14. Bob throws away the right row and Alice's score is now 11.
 * In the second round Alice divides the row to [6], [2,3]. This time Bob throws away the left row and
 * Alice's score becomes 16 (11 + 5).
 * The last round Alice has only one choice to divide the row which is [2], [3]. Bob throws away the right
 * row and Alice's score is now 18 (16 + 2). The game ends because only one stone is remaining in the row.
 *
 * Example 2:
 *
 * Input: stoneValue = [7,7,7,7,7,7,7]
 * Output: 28
 *
 * Example 3:
 *
 * Input: stoneValue = [4]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= stoneValue.length <= 500
 *
 * - 1 <= stoneValue[i] <= 10^6
 */
public class Solution1563_StoneGameV_Approach1 {

    int[][] f;

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        f = new int[n][n];
        return dfs(stoneValue, 0, n - 1);
    }

    public int dfs(int[] stoneValue, int left, int right) {
        if (left == right) {
            return 0;
        }
        if (f[left][right] != 0) {
            return f[left][right];
        }

        int sum = 0;
        for (int i = left; i <= right; ++i) {
            sum += stoneValue[i];
        }
        int suml = 0;
        for (int i = left; i < right; ++i) {
            suml += stoneValue[i];
            int sumr = sum - suml;
            if (suml < sumr) {
                f[left][right] = Math.max(
                    f[left][right],
                    dfs(stoneValue, left, i) + suml
                );
            } else if (suml > sumr) {
                f[left][right] = Math.max(
                    f[left][right],
                    dfs(stoneValue, i + 1, right) + sumr
                );
            } else {
                f[left][right] = Math.max(
                    f[left][right],
                    Math.max(
                        dfs(stoneValue, left, i),
                        dfs(stoneValue, i + 1, right)
                    ) + suml
                );
            }
        }
        return f[left][right];
    }
}
