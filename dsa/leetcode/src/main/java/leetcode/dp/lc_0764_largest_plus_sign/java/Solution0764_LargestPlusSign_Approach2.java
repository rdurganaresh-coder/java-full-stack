package leetcode.dp.lc_0764_largest_plus_sign.java;

// Problem: Largest Plus Sign
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/largest-plus-sign/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #764 - Largest Plus Sign (Medium)
 *
 * You are given an integer n. You have an n x n binary grid grid with all values initially 1's except for
 * some indices given in the array mines. The i^th element of the array mines is defined as mines[i] = [x_i,
 * y_i] where grid[x_i][y_i] == 0.
 *
 * Return the order of the largest axis-aligned plus sign of 1's contained in grid. If there is none, return 0.
 *
 * An axis-aligned plus sign of 1's of order k has some center grid[r][c] == 1 along with four arms of
 * length k - 1 going up, down, left, and right, and made of 1's. Note that there could be 0's or 1's beyond
 * the arms of the plus sign, only the relevant area of the plus sign is checked for 1's.
 *
 * Example 1:
 *
 * Input: n = 5, mines = [[4,2]]
 * Output: 2
 * Explanation: In the above grid, the largest plus sign can only be of order 2. One of them is shown.
 *
 * Example 2:
 *
 * Input: n = 1, mines = [[0,0]]
 * Output: 0
 * Explanation: There is no plus sign, so return 0.
 *
 * Constraints:
 *
 * - 1 <= n <= 500
 *
 * - 1 <= mines.length <= 5000
 *
 * - 0 <= x_i, y_i < n
 *
 * - All the pairs (x_i, y_i) are unique.
 */
public class Solution0764_LargestPlusSign_Approach2 {
    public int orderOfLargestPlusSign(int N, int[][] mines) {
        Set<Integer> banned = new HashSet();
        int[][] dp = new int[N][N];
        
        for (int[] mine: mines)
            banned.add(mine[0] * N + mine[1]);
        int ans = 0, count;
        
        for (int r = 0; r < N; ++r) {
            count = 0;
            for (int c = 0; c < N; ++c) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = count;
            }
            
            count = 0;
            for (int c = N-1; c >= 0; --c) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
            }
        }
        
        for (int c = 0; c < N; ++c) {
            count = 0;
            for (int r = 0; r < N; ++r) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
            }
            
            count = 0;
            for (int r = N-1; r >= 0; --r) {
                count = banned.contains(r*N + c) ? 0 : count + 1;
                dp[r][c] = Math.min(dp[r][c], count);
                ans = Math.max(ans, dp[r][c]);
            }
        }
        
        return ans;
    }
}
