package leetcode.matrix.lc_3552_grid_teleportation_traversal.java;

// Problem: Grid Teleportation Traversal
// Approach 1/3: Concise and clear solution in Java – BFS in O(n * m) Time!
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
public class Solution3552_GridTeleportationTraversal_Approach1 {
    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int minMoves(String[] matrix) {
        int rows = matrix.length, cols = matrix[0].length();
        char[][] grid = new char[rows][cols];
        Map<Character, List<int[]>> charLocations = new HashMap<>();

        // Initialize grid and map letter locations
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                char ch = matrix[r].charAt(c);
                grid[r][c] = ch;
                if (Character.isLetter(ch)) {
                    charLocations.putIfAbsent(ch, new ArrayList<>());
                    charLocations.get(ch).add(new int[]{r, c});
                }
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        // Start BFS from (0, 0) or all instances of the letter if it is one
        if (Character.isLetter(grid[0][0])) {
            for (int[] loc : charLocations.get(grid[0][0])) {
                queue.offer(loc);
                grid[loc[0]][loc[1]] = '*';
            }
        } else {
            queue.offer(new int[]{0, 0});
            grid[0][0] = '*';
        }

        if (grid[rows - 1][cols - 1] == '*') return 0;

        int steps = 1;

        // BFS to find the shortest path
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] loc = queue.poll();
                int r = loc[0], c = loc[1];

                for (int[] dir : DIRS) {
                    int newR = r + dir[0], newC = c + dir[1];

                    if (isValid(newR, newC, grid)) {
                        if (grid[newR][newC] == '.') {
                            grid[newR][newC] = '*';
                            if (newR == rows - 1 && newC == cols - 1) return steps;
                            queue.offer(new int[]{newR, newC});
                        } else if (Character.isLetter(grid[newR][newC])) {
                            for (int[] portal : charLocations.get(grid[newR][newC])) {
                                if (grid[portal[0]][portal[1]] != '*') {
                                    queue.offer(portal);
                                    grid[portal[0]][portal[1]] = '*';
                                    if (portal[0] == rows - 1 && portal[1] == cols - 1) return steps;
                                }
                            }
                        }
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    // Check if coordinates are within bounds
    private boolean isValid(int r, int c, char[][] grid) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length;
    }
}
