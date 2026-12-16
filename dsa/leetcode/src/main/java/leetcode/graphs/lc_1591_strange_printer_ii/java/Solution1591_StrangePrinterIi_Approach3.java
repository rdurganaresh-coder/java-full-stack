package leetcode.graphs.lc_1591_strange_printer_ii.java;

// Problem: Strange Printer II
// Approach 3/3: im the best 
// Source: https://leetcode.com/problems/strange-printer-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1591 - Strange Printer II (Hard)
 *
 * There is a strange printer with the following two special requirements:
 *
 * - On each turn, the printer will print a solid rectangular pattern of a single color on the grid. This
 * will cover up the existing colors in the rectangle.
 *
 * - Once the printer has used a color for the above operation, the same color cannot be used again.
 *
 * You are given a m x n matrix targetGrid, where targetGrid[row][col] is the color in the position (row,
 * col) of the grid.
 *
 * Return true if it is possible to print the matrix targetGrid, otherwise, return false.
 *
 * Example 1:
 *
 * Input: targetGrid = [[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]
 * Output: true
 *
 * Example 2:
 *
 * Input: targetGrid = [[1,1,1,1],[1,1,3,3],[1,1,3,4],[5,5,1,4]]
 * Output: true
 *
 * Example 3:
 *
 * Input: targetGrid = [[1,2,1],[2,1,2],[1,2,1]]
 * Output: false
 * Explanation: It is impossible to form targetGrid because it is not allowed to print the same color in
 * different turns.
 *
 * Constraints:
 *
 * - m == targetGrid.length
 *
 * - n == targetGrid[i].length
 *
 * - 1 <= m, n <= 60
 *
 * - 1 <= targetGrid[row][col] <= 60
 */
public class Solution1591_StrangePrinterIi_Approach3 {
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;
        
        // 1. Find boundaries for each color (1-60)
        int[] minR = new int[61], maxR = new int[61];
        int[] minC = new int[61], maxC = new int[61];
        Arrays.fill(minR, 61); Arrays.fill(minC, 61);
        Arrays.fill(maxR, -1); Arrays.fill(maxC, -1);
        
        Set<Integer> colors = new HashSet<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int c = targetGrid[i][j];
                colors.add(c);
                minR[c] = Math.min(minR[c], i);
                maxR[c] = Math.max(maxR[c], i);
                minC[c] = Math.min(minC[c], j);
                maxC[c] = Math.max(maxC[c], j);
            }
        }
        
        // 2. Build Dependency Graph
        List<Integer>[] adj = new ArrayList[61];
        for (int i = 0; i < 61; i++) adj[i] = new ArrayList<>();
        int[] inDegree = new int[61];
        
        for (int color : colors) {
            // Check the rectangular area of 'color'
            for (int r = minR[color]; r <= maxR[color]; r++) {
                for (int c = minC[color]; c <= maxC[color]; c++) {
                    int otherColor = targetGrid[r][c];
                    if (otherColor != color) {
                        // color must be printed BEFORE otherColor
                        if (!adj[color].contains(otherColor)) {
                            adj[color].add(otherColor);
                            inDegree[otherColor]++;
                        }
                    }
                }
            }
        }
        
        // 3. Kahn's Algorithm (Topological Sort)
        Queue<Integer> queue = new LinkedList<>();
        for (int color : colors) {
            if (inDegree[color] == 0) queue.offer(color);
        }
        
        int count = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            count++;
            for (int v : adj[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) queue.offer(v);
            }
        }
        
        return count == colors.size();
    }
}
