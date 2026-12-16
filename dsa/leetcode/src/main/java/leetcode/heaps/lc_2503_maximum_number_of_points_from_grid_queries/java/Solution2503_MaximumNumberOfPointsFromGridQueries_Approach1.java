package leetcode.heaps.lc_2503_maximum_number_of_points_from_grid_queries.java;

// Problem: Maximum Number of Points From Grid Queries
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-number-of-points-from-grid-queries/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2503 - Maximum Number of Points From Grid Queries (Hard)
 *
 * You are given an m x n integer matrix grid and an array queries of size k.
 *
 * Find an array answer of size k such that for each integer queries[i] you start in the top left cell of
 * the matrix and repeat the following process:
 *
 * - If queries[i] is strictly greater than the value of the current cell that you are in, then you get one
 * point if it is your first time visiting this cell, and you can move to any adjacent cell in all 4
 * directions: up, down, left, and right.
 *
 * - Otherwise, you do not get any points, and you end this process.
 *
 * After the process, answer[i] is the maximum number of points you can get. Note that for each query you
 * are allowed to visit the same cell multiple times.
 *
 * Return the resulting array answer.
 *
 * Example 1:
 *
 * Input: grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
 * Output: [5,8,1]
 * Explanation: The diagrams above show which cells we visit to get points for each query.
 *
 * Example 2:
 *
 * Input: grid = [[5,2,1],[1,1,2]], queries = [3]
 * Output: [0]
 * Explanation: We can not get any points because the value of the top left cell is already greater than or
 * equal to 3.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 2 <= m, n <= 1000
 *
 * - 4 <= m * n <= 10^5
 *
 * - k == queries.length
 *
 * - 1 <= k <= 10^4
 *
 * - 1 <= grid[i][j], queries[i] <= 10^6
 */
public class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1 {

    public int[] maxPoints(int[][] grid, int[] queries) {
        int rowCount = grid.length, colCount = grid[0].length;
        int[] result = new int[queries.length];
        // Directions for moving in 4 directions (right, down, left, up)
        int[][] DIRECTIONS = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        // Iterate through each query value
        for (int queryIndex = 0; queryIndex < queries.length; queryIndex++) {
            int queryValue = queries[queryIndex];
            Queue<int[]> bfsQueue = new LinkedList<>();
            // Start BFS from the top-left corner
            bfsQueue.add(new int[] { 0, 0 });
            boolean[][] visited = new boolean[rowCount][colCount];
            // Mark the starting cell as visited
            visited[0][0] = true;
            int points = 0;

            // BFS traversal
            while (!bfsQueue.isEmpty()) {
                int queueSize = bfsQueue.size();
                for (int i = 0; i < queueSize; i++) {
                    int[] current = bfsQueue.poll();
                    int currentRow = current[0];
                    int currentCol = current[1];

                    // If the current cell's value is greater than or equal to
                    // queryValue, stop expanding from here
                    if (grid[currentRow][currentCol] >= queryValue) continue;

                    // Count the valid cell
                    points++;

                    // Explore all four possible directions
                    for (int[] direction : DIRECTIONS) {
                        int newRow = currentRow + direction[0];
                        int newCol = currentCol + direction[1];

                        // Ensure the new position is within bounds and has not
                        // been visited
                        if (
                            newRow >= 0 &&
                            newCol >= 0 &&
                            newRow < rowCount &&
                            newCol < colCount &&
                            !visited[newRow][newCol] &&
                            grid[newRow][newCol] < queryValue
                        ) {
                            bfsQueue.add(new int[] { newRow, newCol });
                            // Mark the new cell as visited
                            visited[newRow][newCol] = true;
                        }
                    }
                }
            }
            // Store the result for the current query
            result[queryIndex] = points;
        }
        return result;
    }
}
