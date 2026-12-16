package leetcode.matrix.lc_1765_map_of_highest_peak.java;

// Problem: Map of Highest Peak
// Approach 3/3: Beats 98.29% | Without BFS | With BFS | Matrix | Solution for LeetCode#1765
// Source: https://leetcode.com/problems/map-of-highest-peak/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1765 - Map of Highest Peak (Medium)
 *
 * You are given an integer matrix isWater of size m x n that represents a map of land and water cells.
 *
 * - If isWater[i][j] == 0, cell (i, j) is a land cell.
 *
 * - If isWater[i][j] == 1, cell (i, j) is a water cell.
 *
 * You must assign each cell a height in a way that follows these rules:
 *
 * - The height of each cell must be non-negative.
 *
 * - If the cell is a water cell, its height must be 0.
 *
 * - Any two adjacent cells must have an absolute height difference of at most 1. A cell is adjacent to
 * another cell if the former is directly north, east, south, or west of the latter (i.e., their sides are
 * touching).
 *
 * Find an assignment of heights such that the maximum height in the matrix is maximized.
 *
 * Return an integer matrix height of size m x n where height[i][j] is cell (i, j)'s height. If there are
 * multiple solutions, return any of them.
 *
 * Example 1:
 *
 * Input: isWater = [[0,1],[0,0]]
 * Output: [[1,0],[2,1]]
 * Explanation: The image shows the assigned heights of each cell.
 * The blue cell is the water cell, and the green cells are the land cells.
 *
 * Example 2:
 *
 * Input: isWater = [[0,0,1],[1,0,0],[0,0,0]]
 * Output: [[1,1,0],[0,1,1],[1,2,2]]
 * Explanation: A height of 2 is the maximum possible height of any assignment.
 * Any height assignment that has a maximum height of 2 while still meeting the rules will also be accepted.
 *
 * Constraints:
 *
 * - m == isWater.length
 *
 * - n == isWater[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - isWater[i][j] is 0 or 1.
 *
 * - There is at least one water cell.
 *
 * Note: This question is the same as 542: https://leetcode.com/problems/01-matrix/
 */
public class Solution1765_MapOfHighestPeak_Approach3 {
    public int[][] highestPeak(int[][] isWater) {
        int m=isWater.length;
        int n=isWater[0].length;

        // Initialize result matrix with same dimensions as input
        int[][] matrix=new int[m][n];

        // Queue to perform BFS
        Queue<int[]> que=new LinkedList<>();


        // Initialize matrix and queue
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(isWater[i][j]==1){
                    // Water cells have height 0 and are added to queue
                    que.add(new int[]{i,j});
                }
                else{
                    // Mark land cells as unvisited (-1)
                    matrix[i][j]=-1;
                }
            }
        }


        // Possible directions: right, left, down, up
        int[][] directions={ {0,1}, {0,-1}, {1,0}, {-1,0} };

        //BFS Traverse
        while(!que.isEmpty()){
            int[] arr=que.poll();
            int r=arr[0];
            int c=arr[1];

            // Check all adjacent cells
            for(int[] dir:directions){
                int nr=r+dir[0];
                int nc=c+dir[1];

                // If adjacent cell is within boundary and unvisited
                if(nr>=0 && nr<m && nc>=0 && nc<n && matrix[nr][nc]==-1){
                    // Set height to 1 more than current cell
                    matrix[nr][nc]=matrix[r][c]+1;  

                    // Add to queue for further exploration
                    que.add(new int[]{nr,nc});      
                } 
            }
        }

        return matrix;
    }
}
