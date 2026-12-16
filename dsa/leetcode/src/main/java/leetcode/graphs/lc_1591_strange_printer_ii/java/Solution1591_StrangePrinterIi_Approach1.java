package leetcode.graphs.lc_1591_strange_printer_ii.java;

// Problem: Strange Printer II
// Approach 1/3: 31/10/26 - Topological sorting
// Source: https://leetcode.com/problems/strange-printer-ii/

import java.util.*;

// Intuition:
// - Each color must be printed exactly once, using a solid rectangle.
// - We can print a color's bounding rectangle, but this may overwrite cells
//   that ultimately need to contain other colors.
// - Therefore, the order in which we print colors matters.

// Approach:
// 1. Find the bounding rectangle of every color.
//    - sR = minimum row
//    - sC = minimum column
//    - eR = maximum row
//    - eC = maximum column
//    These bounds cover every occurrence of that color.

// 2. Build a directed graph representing printing dependencies.
//    - Consider the bounding rectangle of each color A.
//    - If a cell inside A's rectangle has target color B, where A != B,
//      then A must be printed before B.
//    - Otherwise, printing A after B would overwrite that cell.
//    - Add a directed edge A -> B.
//    - Avoid duplicate edges so indegrees are counted correctly.

// 3. Perform topological sorting using Kahn's algorithm.
//    - Calculate the indegree of each color.
//    - Add every color with indegree 0 to a queue.
//    - These colors have no prerequisites and can be printed first.
//    - Remove a color from the queue and consider it printed.
//    - Decrease the indegree of all its neighboring colors.
//    - Whenever a neighbor's indegree becomes 0, add it to the queue.

// 4. Decide the result.
//    - Count how many distinct colors actually appear in the grid.
//    - If topological sorting processes every such color, return true.
//    - Otherwise, some dependency cycle exists, so return false.

// Why does a cycle make printing impossible?
// - If A -> B, A must be printed before B.
// - If B -> C, B must be printed before C.
// - If C -> A, C must be printed before A.
// - These constraints contradict one another, so no valid order exists.

// Why not simply mark removed cells as -1?
// - A cell's target color does not necessarily tell us which color
//   should be printed first.
// - We must consider the entire bounding rectangle, including cells
//   that currently contain other colors.
// - The dependency graph captures all these constraints together.

// Complexity:
// - Let C be the number of distinct colors, with C <= 60.
// - Finding bounding rectangles takes O(m * n).
// - Building dependencies takes O(C * m * n).
// - Topological sorting takes O(C^2) with an adjacency matrix.
// - Total time: O(C * m * n + C^2).
// - Auxiliary space: O(C^2).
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
public class Solution1591_StrangePrinterIi_Approach1 {
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;

        //sR,sC,eR,eC
        int[][] bounds = new int[61][4];

        for(int i=1;i<=60;i++) {
            bounds[i][0] = Integer.MAX_VALUE;
            bounds[i][1] = Integer.MAX_VALUE;
            bounds[i][2] = Integer.MIN_VALUE;
            bounds[i][3] = Integer.MIN_VALUE;
        }

        for(int r=0;r<m;r++) {
            for(int c=0;c<n;c++) {
                int clr = targetGrid[r][c];

                bounds[clr][0] = Math.min(bounds[clr][0],r);
                bounds[clr][1] = Math.min(bounds[clr][1],c);
                bounds[clr][2] = Math.max(bounds[clr][2],r);
                bounds[clr][3] = Math.max(bounds[clr][3],c);
            }
        }

        boolean[][] hasEdge = new boolean[61][61];
        int[] indegree = new int[61];

        for(int clr=1;clr<=60;clr++) {
            int sR = bounds[clr][0];
            int sC = bounds[clr][1];
            int eR = bounds[clr][2];
            int eC = bounds[clr][3];

            if(sR == Integer.MAX_VALUE)
                continue;

            for(int r=sR;r<=eR;r++) {
                for(int c=sC;c<=eC;c++) {
                    int newClr = targetGrid[r][c];

                    if(newClr != clr && !hasEdge[clr][newClr]) {
                        hasEdge[clr][newClr] = true;
                        indegree[newClr]++;
                    }
                }
            }
        }

        Queue<Integer> q = new LinkedList<>();
        int coloured = 0;

        for(int clr=1;clr<=60;clr++) {
            if(bounds[clr][0] != Integer.MAX_VALUE) {
                coloured++;
                if(indegree[clr] == 0)
                    q.offer(clr);
            }
        }

        while(!q.isEmpty()) {
            
            int clr = q.poll();
            System.out.println(":"+clr);
            coloured--;

            for(int nxtClr=1;nxtClr<=60;nxtClr++) {
                if(clr == nxtClr)
                    continue;
                
                if(hasEdge[clr][nxtClr]) {
                    if(--indegree[nxtClr] == 0)
                        q.offer(nxtClr);
                }
            }

        }

        return coloured == 0;
    }
}
