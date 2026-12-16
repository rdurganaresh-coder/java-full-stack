package leetcode.dp.lc_2617_minimum_number_of_visited_cells_in_a_grid.java;

// Problem: Minimum Number of Visited Cells in a Grid
// Approach 1/1: beginner friendly
// Source: https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2617 - Minimum Number of Visited Cells in a Grid (Hard)
 *
 * You are given a 0-indexed m x n integer matrix grid. Your initial position is at the top-left cell (0, 0).
 *
 * Starting from the cell (i, j), you can move to one of the following cells:
 *
 * - Cells (i, k) with j < k <= grid[i][j] + j (rightward movement), or
 *
 * - Cells (k, j) with i < k <= grid[i][j] + i (downward movement).
 *
 * Return the minimum number of cells you need to visit to reach the bottom-right cell (m - 1, n - 1). If
 * there is no valid path, return -1.
 *
 * Example 1:
 *
 * Input: grid = [[3,4,2,1],[4,2,3,1],[2,1,0,0],[2,4,0,0]]
 * Output: 4
 * Explanation: The image above shows one of the paths that visits exactly 4 cells.
 *
 * Example 2:
 *
 * Input: grid = [[3,4,2,1],[4,2,1,1],[2,1,1,0],[3,4,1,0]]
 * Output: 3
 * Explanation: The image above shows one of the paths that visits exactly 3 cells.
 *
 * Example 3:
 *
 * Input: grid = [[2,1,0],[1,0,0]]
 * Output: -1
 * Explanation: It can be proven that no path exists.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 10^5
 *
 * - 1 <= m * n <= 10^5
 *
 * - 0 <= grid[i][j] < m * n
 *
 * - grid[m - 1][n - 1] == 0
 */
public class Solution2617_MinimumNumberOfVisitedCellsInAGrid {
    public int minimumVisitedCells(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        // distance to each cell; -1 = not reached yet
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, -1);

        // For each row i, rowSets[i] contains all js in [0..n-1] not yet visited in that row
        TreeSet<Integer>[] rowSets = new TreeSet[m];
        for (int i = 0; i < m; i++) {
            rowSets[i] = new TreeSet<>();
            for (int j = 0; j < n; j++) rowSets[i].add(j);
        }
        // For each col j, colSets[j] contains all is in [0..m-1] not yet visited in that col
        TreeSet<Integer>[] colSets = new TreeSet[n];
        for (int j = 0; j < n; j++) {
            colSets[j] = new TreeSet<>();
            for (int i = 0; i < m; i++) colSets[j].add(i);
        }

        Deque<int[]> q = new ArrayDeque<>();
        dist[0][0] = 1;
        q.addLast(new int[]{0, 0});
        rowSets[0].remove(0);
        colSets[0].remove(0);

        while (!q.isEmpty()) {
            int[] cur = q.removeFirst();
            int x = cur[0], y = cur[1], d = dist[x][y];
            int jump = grid[x][y];

            // 1) Sweep right in row x: all j in (y, y+jump]
            Integer j = rowSets[x].higher(y);
            while (j != null && j <= y + jump) {
                dist[x][j] = d + 1;
                q.addLast(new int[]{x, j});
                rowSets[x].remove(j);
                colSets[j].remove(x);
                j = rowSets[x].higher(j);
            }

            // 2) Sweep down in col y: all i in (x, x+jump]
            Integer i = colSets[y].higher(x);
            while (i != null && i <= x + jump) {
                dist[i][y] = d + 1;
                q.addLast(new int[]{i, y});
                colSets[y].remove(i);
                rowSets[i].remove(y);
                i = colSets[y].higher(i);
            }
        }

        return dist[m - 1][n - 1];
    }
}
