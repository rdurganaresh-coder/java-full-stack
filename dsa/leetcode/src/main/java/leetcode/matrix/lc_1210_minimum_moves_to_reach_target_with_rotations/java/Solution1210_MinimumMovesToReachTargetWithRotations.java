package leetcode.matrix.lc_1210_minimum_moves_to_reach_target_with_rotations.java;

// Problem: Minimum Moves to Reach Target with Rotations
// Approach 1/1: Java - DFS instead of BFS - Beats 100%
// Source: https://leetcode.com/problems/minimum-moves-to-reach-target-with-rotations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1210 - Minimum Moves to Reach Target with Rotations (Hard)
 *
 * In an n*n grid, there is a snake that spans 2 cells and starts moving from the top left corner at (0, 0)
 * and (0, 1). The grid has empty cells represented by zeros and blocked cells represented by ones. The
 * snake wants to reach the lower right corner at (n-1, n-2) and (n-1, n-1).
 *
 * In one move the snake can:
 *
 * - Move one cell to the right if there are no blocked cells there. This move keeps the horizontal/vertical
 * position of the snake as it is.
 *
 * - Move down one cell if there are no blocked cells there. This move keeps the horizontal/vertical
 * position of the snake as it is.
 *
 * - Rotate clockwise if it's in a horizontal position and the two cells under it are both empty. In that
 * case the snake moves from (r, c) and (r, c+1) to (r, c) and (r+1, c).
 *
 * - Rotate counterclockwise if it's in a vertical position and the two cells to its right are both empty.
 * In that case the snake moves from (r, c) and (r+1, c) to (r, c) and (r, c+1).
 *
 * Return the minimum number of moves to reach the target.
 *
 * If there is no way to reach the target, return -1.
 *
 * Example 1:
 *
 * Input: grid = [[0,0,0,0,0,1],
 *                [1,1,0,0,1,0],
 *                [0,0,0,0,1,1],
 *                [0,0,1,0,1,0],
 *                [0,1,1,0,0,0],
 *                [0,1,1,0,0,0]]
 * Output: 11
 * Explanation:
 * One possible solution is [right, right, rotate clockwise, right, down, down, down, down, rotate
 * counterclockwise, right, down].
 *
 * Example 2:
 *
 * Input: grid = [[0,0,1,1,1,1],
 *                [0,0,0,0,1,1],
 *                [1,1,0,0,0,1],
 *                [1,1,1,0,0,1],
 *                [1,1,1,0,0,1],
 *                [1,1,1,0,0,0]]
 * Output: 9
 *
 * Constraints:
 *
 * - 2 <= n <= 100
 *
 * - 0 <= grid[i][j] <= 1
 *
 * - It is guaranteed that the snake starts at empty cells.
 */
public class Solution1210_MinimumMovesToReachTargetWithRotations {
    private static final int INF = Integer.MAX_VALUE / 2;
    private static final int HORIZONTAL = 0, VERTICAL = 1;

    private int n;
    private int[][] grid;
    private int[][][] memo;

    public int minimumMoves(int[][] grid) {
        this.n = grid.length;
        this.grid = grid;
        this.memo = new int[n][n][2];
        for (int[][] row : memo) {
            for (int[] cell : row) Arrays.fill(cell, -1);
        }

        int res = solve(HORIZONTAL, 0, 0);
        return res >= INF ? -1 : res;
    }

    private int solve(int dir, int i, int j) {
        if (memo[i][j][dir] != -1) return memo[i][j][dir];

        int res = slide(dir, i, j);
        // Rotate, then slide in the other orientation. Calling slide (not solve)
        // here is what avoids the infinite rotate-back-and-forth cycle.
        if (canRotate(i, j)) res = Math.min(res, 1 + slide(1 - dir, i, j));

        return memo[i][j][dir] = res;
    }

    // Best result when the first move is a slide (right or down)
    private int slide(int dir, int i, int j) {
        if (dir == HORIZONTAL && i == n - 1 && j == n - 2) return 0;

        int res = INF;
        if (dir == HORIZONTAL) {
            if (j + 2 < n && grid[i][j + 2] == 0) res = Math.min(res, 1 + solve(HORIZONTAL, i, j + 1));
            if (canRotate(i, j)) res = Math.min(res, 1 + solve(HORIZONTAL, i + 1, j));
        } else {
            if (i + 2 < n && grid[i + 2][j] == 0) res = Math.min(res, 1 + solve(VERTICAL, i + 1, j));
            if (canRotate(i, j)) res = Math.min(res, 1 + solve(VERTICAL, i, j + 1));
        }
        return res;
    }

    // The 2x2 block with top-left (i, j) is clear
    private boolean canRotate(int i, int j) {
        return i + 1 < n && j + 1 < n
            && grid[i + 1][j] == 0 && grid[i][j + 1] == 0 && grid[i + 1][j + 1] == 0;
    }
}
