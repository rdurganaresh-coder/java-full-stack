package leetcode.dp.lc_3276_select_cells_in_grid_with_maximum_score.java;

// Problem: Select Cells in Grid With Maximum Score
// Approach 1/1: 🚀 [Java/C++/Python] Optimal O(V * 2^M * M) Bitmask DP | Clean 1024-State Solution
// Source: https://leetcode.com/problems/select-cells-in-grid-with-maximum-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3276 - Select Cells in Grid With Maximum Score (Hard)
 *
 * You are given a 2D matrix grid consisting of positive integers.
 *
 * You have to select one or more cells from the matrix such that the following conditions are satisfied:
 *
 * - No two selected cells are in the same row of the matrix.
 *
 * - The values in the set of selected cells are unique.
 *
 * Your score will be the sum of the values of the selected cells.
 *
 * Return the maximum score you can achieve.
 *
 * Example 1:
 *
 * Input: grid = [[1,2,3],[4,3,2],[1,1,1]]
 *
 * Output: 8
 *
 * Explanation:
 *
 * We can select the cells with values 1, 3, and 4 that are colored above.
 *
 * Example 2:
 *
 * Input: grid = [[8,7,6],[8,3,2]]
 *
 * Output: 15
 *
 * Explanation:
 *
 * We can select the cells with values 7 and 8 that are colored above.
 *
 * Constraints:
 *
 * - 1 <= grid.length, grid[i].length <= 10
 *
 * - 1 <= grid[i][j] <= 100
 */
public class Solution3276_SelectCellsInGridWithMaximumScore {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size(), n = grid.get(0).size();
        int[] rowMask = new int[101];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                rowMask[grid.get(r).get(c)] |= (1 << r);
            }
        }
        int numStates = 1 << m;
        int[] dp = new int[numStates];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int v = 1; v <= 100; v++) {
            if (rowMask[v] == 0) continue;
            int[] nextDp = dp.clone();
            int rowsWithV = rowMask[v];
            for (int mask = 0; mask < numStates; mask++) {
                if (dp[mask] == -1) continue;
                for (int r = 0; r < m; r++) {
                    if ((rowsWithV & (1 << r)) != 0 && (mask & (1 << r)) == 0) {
                        int nextMask = mask | (1 << r);
                        nextDp[nextMask] = Math.max(nextDp[nextMask], dp[mask] + v);
                    }
                }
            }
            dp = nextDp;
        }
        int ans = 0;
        for (int s : dp) ans = Math.max(ans, s);
        return ans;
    }
}
