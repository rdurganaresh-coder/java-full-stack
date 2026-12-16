package leetcode.matrix.lc_1091_shortest_path_in_binary_matrix.java;

// Problem: Shortest Path in Binary Matrix
// Approach 2/3: Easy Java Solution, using BFS
// Source: https://leetcode.com/problems/shortest-path-in-binary-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1091 - Shortest Path in Binary Matrix (Medium)
 *
 * Given an n x n binary matrix grid, return the length of the shortest clear path in the matrix. If there
 * is no clear path, return -1.
 *
 * A clear path in a binary matrix is a path from the top-left cell (i.e., (0, 0)) to the bottom-right cell
 * (i.e., (n - 1, n - 1)) such that:
 *
 * - All the visited cells of the path are 0.
 *
 * - All the adjacent cells of the path are 8-directionally connected (i.e., they are different and they
 * share an edge or a corner).
 *
 * The length of a clear path is the number of visited cells of this path.
 *
 * Example 1:
 *
 * Input: grid = [[0,1],[1,0]]
 * Output: 2
 *
 * Example 2:
 *
 * Input: grid = [[0,0,0],[1,1,0],[1,1,0]]
 * Output: 4
 *
 * Example 3:
 *
 * Input: grid = [[1,0,0],[1,1,0],[1,1,0]]
 * Output: -1
 *
 * Constraints:
 *
 * - n == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= n <= 100
 *
 * - grid[i][j] is 0 or 1
 */
public class Solution1091_ShortestPathInBinaryMatrix_Approach2 {
    // Custom class to store coordinates and path length
    class Cell {
        int row, col, steps;
        
        Cell(int row, int col, int steps) {
            this.row = row;
            this.col = col;
            this.steps = steps;
        }
    }
    
    public int shortestPathBinaryMatrix(int[][] grid) {
        return bfs(grid, 0, 0, grid.length - 1, grid[0].length - 1);
    }
    
    public int bfs(int[][] grid, int startRow, int startCol, int targetRow, int targetCol) {
        Queue<Cell> queue = new LinkedList<>();
        queue.add(new Cell(startRow, startCol, 1));
        
        while (!queue.isEmpty()) {
            Cell current = queue.remove();
            int r = current.row;
            int c = current.col;
            int steps = current.steps;
    
            // Check bounds and if cell is not blocked
            if (r >= 0 && c >= 0 && r < grid.length && c < grid[0].length && grid[r][c] != 1) {
                // Mark current cell as visited
                grid[r][c] = 1;
    
                // Target reached
                if (r == targetRow && c == targetCol)
                    return steps;
    
                // Move in 8 directions
                queue.add(new Cell(r - 1, c, steps + 1));
                queue.add(new Cell(r - 1, c + 1, steps + 1));
                queue.add(new Cell(r, c + 1, steps + 1));
                queue.add(new Cell(r + 1, c + 1, steps + 1));
                queue.add(new Cell(r + 1, c, steps + 1));
                queue.add(new Cell(r + 1, c - 1, steps + 1));
                queue.add(new Cell(r, c - 1, steps + 1));
                queue.add(new Cell(r - 1, c - 1, steps + 1));
            }
        }
    
        // No valid path exists
        return -1;
    }
}
