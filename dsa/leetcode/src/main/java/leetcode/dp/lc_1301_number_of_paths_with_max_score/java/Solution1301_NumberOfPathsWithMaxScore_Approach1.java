package leetcode.dp.lc_1301_number_of_paths_with_max_score.java;

// Problem: Number of Paths with Max Score
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-paths-with-max-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1301 - Number of Paths with Max Score (Hard)
 *
 * You are given a square board of characters. You can move on the board starting at the bottom right square
 * marked with the character 'S'.
 *
 * You need to reach the top left square marked with the character 'E'. The rest of the squares are labeled
 * either with a numeric character 1, 2, ..., 9 or with an obstacle 'X'. In one move you can go up, left or
 * up-left (diagonally) only if there is no obstacle there.
 *
 * Return a list of two integers: the first integer is the maximum sum of numeric characters you can
 * collect, and the second is the number of such paths that you can take to get that maximum sum, taken
 * modulo 10^9 + 7.
 *
 * In case there is no path, return [0, 0].
 *
 * Example 1:
 *
 * Input: board = ["E23","2X2","12S"]
 * Output: [7,1]
 *
 * Example 2:
 *
 * Input: board = ["E12","1X1","21S"]
 * Output: [4,2]
 *
 * Example 3:
 *
 * Input: board = ["E11","XXX","11S"]
 * Output: [0,0]
 *
 * Constraints:
 *
 * - 2 <= board.length == board[i].length <= 100
 */
public class Solution1301_NumberOfPathsWithMaxScore_Approach1 {

    private final int MOD = 1000000007;

    public int[] pathsWithMaxScore(List<String> board) {
        int n = board.size();
        int[][][] dp = new int[n][n][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j][0] = -1;
            }
        }
        dp[n - 1][n - 1][0] = 0;
        dp[n - 1][n - 1][1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (
                    !(i == n - 1 && j == n - 1) && board.get(i).charAt(j) != 'X'
                ) {
                    update(dp, i, j, i + 1, j, n);
                    update(dp, i, j, i, j + 1, n);
                    update(dp, i, j, i + 1, j + 1, n);
                    if (dp[i][j][0] != -1) {
                        dp[i][j][0] +=
                            board.get(i).charAt(j) == 'E'
                                ? 0
                                : board.get(i).charAt(j) - '0';
                    }
                }
            }
        }
        if (dp[0][0][0] != -1) {
            return new int[] { dp[0][0][0], dp[0][0][1] % MOD };
        }
        return new int[] { 0, 0 };
    }

    private void update(int[][][] dp, int x, int y, int u, int v, int n) {
        if (u >= n || v >= n || dp[u][v][0] == -1) {
            return;
        }
        if (dp[u][v][0] > dp[x][y][0]) {
            dp[x][y][0] = dp[u][v][0];
            dp[x][y][1] = dp[u][v][1];
        } else if (dp[u][v][0] == dp[x][y][0]) {
            dp[x][y][1] = (dp[x][y][1] + dp[u][v][1]) % MOD;
        }
    }
}
