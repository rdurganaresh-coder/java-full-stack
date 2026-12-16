package leetcode.heaps.lc_1631_path_with_minimum_effort.java;

// Problem: Path With Minimum Effort
// Approach 1/1: 【Video】Simple Solution with Min Heap and BFS - Python, JavaScript, Java and C++
// Source: https://leetcode.com/problems/path-with-minimum-effort/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1631 - Path With Minimum Effort (Medium)
 *
 * You are a hiker preparing for an upcoming hike. You are given heights, a 2D array of size rows x columns,
 * where heights[row][col] represents the height of cell (row, col). You are situated in the top-left cell,
 * (0, 0), and you hope to travel to the bottom-right cell, (rows-1, columns-1) (i.e., 0-indexed). You can
 * move up, down, left, or right, and you wish to find a route that requires the minimum effort.
 *
 * A route's effort is the maximum absolute difference in heights between two consecutive cells of the route.
 *
 * Return the minimum effort required to travel from the top-left cell to the bottom-right cell.
 *
 * Example 1:
 *
 * Input: heights = [[1,2,2],[3,8,2],[5,3,5]]
 * Output: 2
 * Explanation: The route of [1,3,5,3,5] has a maximum absolute difference of 2 in consecutive cells.
 * This is better than the route of [1,2,2,2,5], where the maximum absolute difference is 3.
 *
 * Example 2:
 *
 * Input: heights = [[1,2,3],[3,8,4],[5,3,5]]
 * Output: 1
 * Explanation: The route of [1,2,3,4,5] has a maximum absolute difference of 1 in consecutive cells, which
 * is better than route [1,3,5,3,5].
 *
 * Example 3:
 *
 * Input: heights = [[1,2,1,1,1],[1,2,1,2,1],[1,2,1,2,1],[1,2,1,2,1],[1,1,1,2,1]]
 * Output: 0
 * Explanation: This route does not require any effort.
 *
 * Constraints:
 *
 * - rows == heights.length
 *
 * - columns == heights[i].length
 *
 * - 1 <= rows, columns <= 100
 *
 * - 1 <= heights[i][j] <= 10^6
 */
public class Solution1631_PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        if (heights.length == 0) {
            return 0;
        }
        
        int rows = heights.length;
        int cols = heights[0].length;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [effort, row, col]
        minHeap.offer(new int[]{0, 0, 0});
        int maxEffort = 0;
        Set<String> visited = new HashSet<>();

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int effort = current[0];
            int curRow = current[1];
            int curCol = current[2];

            maxEffort = Math.max(maxEffort, effort);
            if (curRow == rows - 1 && curCol == cols - 1) {
                return maxEffort;
            }
            visited.add(curRow + "," + curCol);

            int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
            for (int[] direction : directions) {
                int newRow = curRow + direction[0];
                int newCol = curCol + direction[1];

                if (0 <= newRow && newRow < rows && 0 <= newCol && newCol < cols &&
                    !visited.contains(newRow + "," + newCol)) {
                    int newEffort = Math.abs(heights[newRow][newCol] - heights[curRow][curCol]);
                    minHeap.offer(new int[]{newEffort, newRow, newCol});
                }
            }
        }
        
        return maxEffort;        
    }
}
