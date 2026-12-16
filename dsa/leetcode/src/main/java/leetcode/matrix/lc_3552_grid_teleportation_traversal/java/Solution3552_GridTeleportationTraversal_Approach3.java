package leetcode.matrix.lc_3552_grid_teleportation_traversal.java;

// Problem: Grid Teleportation Traversal
// Approach 3/3: BFS + Deque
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
public class Solution3552_GridTeleportationTraversal_Approach3 {

    int solve(char[][] mat, List<int[]>[] pos) {
        int n = mat.length, m = mat[0].length;
        if (mat[0][0] == '#' || mat[n-1][m-1] == '#')
            return -1;

        int[][] dist = new int[n][m];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        boolean[] used = new boolean[26];
        Deque<int[]> q = new ArrayDeque<>();
        dist[0][0] = 0;
        q.addFirst(new int[]{0, 0});

        int[][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
        while (!q.isEmpty()) {
            int[] cur = q.pollFirst();
            int x = cur[0], y = cur[1];
            int d = dist[x][y];
            if (x == n-1 && y == m-1) 
                return d;

            char c = mat[x][y];
            if (c >= 'A' && c <= 'Z') {
                int idx = c - 'A';
                if (!used[idx]) {
                    used[idx] = true;
                    for (int[] p : pos[idx]) {
                        int px = p[0], py = p[1];
                        if (d < dist[px][py]) {
                            dist[px][py] = d;
                            q.addFirst(new int[]{px, py});
                        }
                    }
                }
            }

            for (int[] dir : dirs) {
                int newX = x + dir[0], newY = y + dir[1];
                if (newX >= 0 && newX< n && newY >= 0 && newY < m
                    && mat[newX][newY] != '#' && d + 1 < dist[newX][newY]) {
                    dist[newX][newY] = d + 1;
                    q.addLast(new int[]{newX, newY});
                }
            }
        }
        return -1;
    }
    
    public int minMoves(String[] matrix) {
        int n = matrix.length, m = matrix[0].length();
    
        List<int[]>[] pos = new List[26];
        char[][] mat = new char[n][m];
        for (int i = 0; i < 26; i++) pos[i] = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            mat[i]= matrix[i].toCharArray();
            for (int j = 0; j < m; j++) {
                char c = mat[i][j];
                if (c >= 'A' && c <= 'Z') {
                    pos[c - 'A'].add(new int[]{i, j});
                }
            }
        }
        return solve(mat, pos);
    }

    
}
