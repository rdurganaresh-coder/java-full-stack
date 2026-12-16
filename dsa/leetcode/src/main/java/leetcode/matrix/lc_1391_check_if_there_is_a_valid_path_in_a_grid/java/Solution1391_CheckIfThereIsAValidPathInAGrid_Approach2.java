package leetcode.matrix.lc_1391_check_if_there_is_a_valid_path_in_a_grid.java;

// Problem: Check if There is a Valid Path in a Grid
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-there-is-a-valid-path-in-a-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1391 - Check if There is a Valid Path in a Grid (Medium)
 *
 * You are given an m x n grid. Each cell of grid represents a street. The street of grid[i][j] can be:
 *
 * - 1 which means a street connecting the left cell and the right cell.
 *
 * - 2 which means a street connecting the upper cell and the lower cell.
 *
 * - 3 which means a street connecting the left cell and the lower cell.
 *
 * - 4 which means a street connecting the right cell and the lower cell.
 *
 * - 5 which means a street connecting the left cell and the upper cell.
 *
 * - 6 which means a street connecting the right cell and the upper cell.
 *
 * You will initially start at the street of the upper-left cell (0, 0). A valid path in the grid is a path
 * that starts from the upper left cell (0, 0) and ends at the bottom-right cell (m - 1, n - 1). The path
 * should only follow the streets.
 *
 * Notice that you are not allowed to change any street.
 *
 * Return true if there is a valid path in the grid or false otherwise.
 *
 * Example 1:
 *
 * Input: grid = [[2,4,3],[6,5,2]]
 * Output: true
 * Explanation: As shown you can start at cell (0, 0) and visit all the cells of the grid to reach (m - 1, n
 * - 1).
 *
 * Example 2:
 *
 * Input: grid = [[1,2,1],[1,2,1]]
 * Output: false
 * Explanation: As shown you the street at cell (0, 0) is not connected with any street of any other cell
 * and you will get stuck at cell (0, 0)
 *
 * Example 3:
 *
 * Input: grid = [[1,1,2]]
 * Output: false
 * Explanation: You will get stuck at cell (0, 1) and you cannot reach cell (0, 2).
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 300
 *
 * - 1 <= grid[i][j] <= 6
 */
public class Solution1391_CheckIfThereIsAValidPathInAGrid_Approach2 {

    class DisjointSet {

        int[] f;

        public DisjointSet(int m, int n) {
            f = new int[m * n];
            for (int i = 0; i < m * n; ++i) {
                f[i] = i;
            }
        }

        public int find(int x) {
            return x == f[x] ? x : (f[x] = find(f[x]));
        }

        public void merge(int x, int y) {
            f[find(x)] = find(y);
        }
    }

    int[] patterns = { 0, 0b1010, 0b0101, 0b1100, 0b0110, 0b1001, 0b0011 };
    int[][] dirs = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
    int[][] grid;
    int m;
    int n;
    DisjointSet ds;

    public boolean hasValidPath(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        ds = new DisjointSet(m, n);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                handler(i, j);
            }
        }
        return ds.find(getId(0, 0)) == ds.find(getId(m - 1, n - 1));
    }

    public int getId(int x, int y) {
        return x * n + y;
    }

    public void handler(int x, int y) {
        int pattern = patterns[grid[x][y]];
        for (int i = 0; i < 4; ++i) {
            if ((pattern & (1 << i)) != 0) {
                int sx = x + dirs[i][0];
                int sy = y + dirs[i][1];
                if (
                    sx >= 0 &&
                    sx < m &&
                    sy >= 0 &&
                    sy < n &&
                    (patterns[grid[sx][sy]] & (1 << ((i + 2) % 4))) != 0
                ) {
                    ds.merge(getId(x, y), getId(sx, sy));
                }
            }
        }
    }
}
