package leetcode.matrix.lc_1254_number_of_closed_islands.java;

// Problem: Number of Closed Islands
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-closed-islands/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1254 - Number of Closed Islands (Medium)
 *
 * Given a 2D grid consists of 0s (land) and 1s (water).  An island is a maximal 4-directionally connected
 * group of 0s and a closed island is an island totally (all left, top, right, bottom) surrounded by 1s.
 *
 * Return the number of closed islands.
 *
 * Example 1:
 *
 * Input: grid = [[1,1,1,1,1,1,1,0],[1,0,0,0,0,1,1,0],[1,0,1,0,1,1,1,0],[1,0,0,0,0,1,0,1],[1,1,1,1,1,1,1,0]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The grid contains four islands of 0s.
 *
 * - The island spanning rows 1 to 3 and columns 1 to 4 is surrounded entirely by 1s. It also encloses the
 * water cell at row 2, column 2. It is therefore closed.
 *
 * - The single 0 at row 3, column 6 has 1s on all four sides, so it is also closed.
 *
 * - The two remaining islands both lie in column 7, which is on the border of the grid, so neither of them
 * is closed.
 *
 * - Two islands are closed, shown in gray, so the answer is 2.
 *
 * Example 2:
 *
 * Input: grid = [[0,0,1,0,0],[0,1,0,1,0],[0,1,1,1,0]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * - The grid contains three islands of 0s.
 *
 * - The single 0 at row 1, column 2 has 1s above it, below it, to its left and to its right, so it is
 * closed. It is shown in gray.
 *
 * - The island formed by rows 0 to 2 of column 0 together with row 0, column 1 lies on the border, so it is
 * not closed.
 *
 * - The island formed by rows 0 to 2 of column 4 together with row 0, column 3 also lies on the border, so
 * it is not closed.
 *
 * - One island is closed, so the answer is 1.
 *
 * Example 3:
 *
 * Input: grid = [[1,1,1,1,1,1,1],[1,0,0,0,0,0,1],[1,0,1,1,1,0,1],[1,0,1,0,1,0,1],[1,0,1,1,1,0,1],[1,0,0,0,0
 * ,0,1],[1,1,1,1,1,1,1]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The grid contains two islands of 0s, one nested inside the other.
 *
 * - The outer island is the ring of 0s occupying rows 1 to 5 and columns 1 to 5. It is enclosed by the
 * outer border of 1s, so it is closed.
 *
 * - The inner island is the single 0 at row 3, column 3. It is enclosed by the inner ring of 1s, so it is
 * also closed.
 *
 * - Both islands are closed, so the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= grid.length, grid[0].length <= 100
 *
 * - 0 <= grid[i][j] <=1
 */
public class Solution1254_NumberOfClosedIslands_Approach1 {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visit = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0 && !visit[i][j] && bfs(i, j, m, n, grid, visit)) {
                    count++;
                }
            }
        }
        return count;
    }

    public boolean bfs(int x, int y, int m, int n, int[][] grid, boolean[][] visit) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{x, y});
        visit[x][y] = true;
        boolean isClosed = true;

        int[] dirx = {0, 1, 0, -1};
        int[] diry = {-1, 0, 1, 0};

        while (!q.isEmpty()) {
            int[] temp = q.poll();
            x = temp[0];
            y = temp[1];

            for (int i = 0; i < 4; i++) {
                int r = x +dirx[i];
                int c = y +diry[i];
                if (r < 0 || r >= m || c < 0 || c >= n) {
                    // (x, y) is a boundary cell.
                    isClosed = false;
                } else if (grid[r][c] == 0 && !visit[r][c]) {
                    q.offer(new int[]{r, c});
                    visit[r][c] = true;
                }
            }
        }

        return isClosed;
    }
}
