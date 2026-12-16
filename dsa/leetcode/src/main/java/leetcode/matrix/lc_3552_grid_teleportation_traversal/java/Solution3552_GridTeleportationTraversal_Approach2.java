package leetcode.matrix.lc_3552_grid_teleportation_traversal.java;

// Problem: Grid Teleportation Traversal
// Approach 2/3: ✅BFS + 0-1 Deque 🔥 C++ || Java || Python
// Source: https://leetcode.com/problems/grid-teleportation-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3552 - Grid Teleportation Traversal (Medium)
 *
 * You are given a 2D character grid matrix of size m x n, represented as an array of strings, where
 * matrix[i][j] represents the cell at the intersection of the i^th row and j^th column. Each cell is one of
 * the following:
 *
 * - '.' representing an empty cell.
 *
 * - '#' representing an obstacle.
 *
 * - An uppercase letter ('A'-'Z') representing a teleportation portal.
 *
 * You start at the top-left cell (0, 0), and your goal is to reach the bottom-right cell (m - 1, n - 1).
 * You can move from the current cell to any adjacent cell (up, down, left, right) as long as the
 * destination cell is within the grid bounds and is not an obstacle.
 *
 * If you step on a cell containing a portal letter and you haven't used that portal letter before, you may
 * instantly teleport to any other cell in the grid with the same letter. This teleportation does not count
 * as a move, but each portal letter can be used at most once during your journey.
 *
 * Return the minimum number of moves required to reach the bottom-right cell. If it is not possible to
 * reach the destination, return -1.
 *
 * Example 1:
 *
 * Input: matrix = ["A..",".A.","..."]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - Before the first move, teleport from (0, 0) to (1, 1).
 *
 * - In the first move, move from (1, 1) to (1, 2).
 *
 * - In the second move, move from (1, 2) to (2, 2).
 *
 * Example 2:
 *
 * Input: matrix = [".#...",".#.#.",".#.#.","...#."]
 *
 * Output: 13
 *
 * Explanation:
 *
 * Constraints:
 *
 * - 1 <= m == matrix.length <= 10^3
 *
 * - 1 <= n == matrix[i].length <= 10^3
 *
 * - matrix[i][j] is either '#', '.', or an uppercase English letter.
 *
 * - matrix[0][0] is not an obstacle.
 */
public class Solution3552_GridTeleportationTraversal_Approach2 {
    private final int[][] d4 = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int minMoves(String[] matrix) {
        int m = matrix.length;
        if (m == 0) return -1;
        int n = matrix[0].length();

        Map<Character, List<int[]>> mp = new HashMap<>();
        for (int i = 0; i < m; ++i) {
            String row = matrix[i];
            for (int j = 0; j < n; ++j) {
                char c = row.charAt(j);
                if (Character.isUpperCase(c)) {
                    mp.computeIfAbsent(c, k -> new ArrayList<>()).add(new int[]{i, j});
                }
            }
        }

        return solve(0, 0, matrix, mp);
    }

    private int solve(int sx, int sy, String[] grid, Map<Character, List<int[]>> mp) {
        int m = grid.length, n = grid[0].length();
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        boolean[] used = new boolean[26];
        Deque<int[]> dq = new ArrayDeque<>();

        dist[sx][sy] = 0;
        dq.offerFirst(new int[]{sx, sy});

        while (!dq.isEmpty()) {
            int[] pos = dq.pollFirst();
            int x = pos[0], y = pos[1];
            int d = dist[x][y];
            char c = grid[x].charAt(y);

            if (Character.isUpperCase(c) && !used[c - 'A']) {
                used[c - 'A'] = true;
                for (int[] p : mp.get(c)) {
                    int nx = p[0], ny = p[1];
                    if (dist[nx][ny] > d) {
                        dist[nx][ny] = d;
                        dq.offerFirst(new int[]{nx, ny});
                    }
                }
            }

            for (int[] dir : d4) {
                int nx = x + dir[0], ny = y + dir[1];
                if (nx < 0 || nx >= m || ny < 0 || ny >= n) continue;
                if (grid[nx].charAt(ny) == '#') continue;
                if (dist[nx][ny] > d + 1) {
                    dist[nx][ny] = d + 1;
                    dq.offerLast(new int[]{nx, ny});
                }
            }
        }

        return dist[m - 1][n - 1] == Integer.MAX_VALUE ? -1 : dist[m - 1][n - 1];
    }
}
