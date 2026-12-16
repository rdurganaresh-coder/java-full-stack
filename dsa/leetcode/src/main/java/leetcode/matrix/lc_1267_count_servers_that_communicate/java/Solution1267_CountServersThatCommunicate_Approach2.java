package leetcode.matrix.lc_1267_count_servers_that_communicate.java;

// Problem: Count Servers that Communicate
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/count-servers-that-communicate/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1267 - Count Servers that Communicate (Medium)
 *
 * You are given a map of a server center, represented as a m * n integer matrix grid, where 1 means that on
 * that cell there is a server and 0 means that it is no server. Two servers are said to communicate if they
 * are on the same row or on the same column.
 *
 * Return the number of servers that communicate with any other server.
 *
 * Example 1:
 *
 * Input: grid = [[1,0],[0,1]]
 * Output: 0
 * Explanation: No servers can communicate with others.
 *
 * Example 2:
 *
 * Input: grid = [[1,0],[1,1]]
 * Output: 3
 * Explanation: All three servers can communicate with at least one other server.
 *
 * Example 3:
 *
 * Input: grid = [[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]
 * Output: 4
 * Explanation: The two servers in the first row can communicate with each other. The two servers in the
 * third column can communicate with each other. The server at right bottom corner can't communicate with
 * any other server.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m <= 250
 *
 * - 1 <= n <= 250
 *
 * - grid[i][j] == 0 or 1
 */
public class Solution1267_CountServersThatCommunicate_Approach2 {

    public int countServers(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int[] rowCounts = new int[grid[0].length];
        int[] colCounts = new int[grid.length];

        // Count servers in each row and each column
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1) {
                    rowCounts[col]++;
                    colCounts[row]++;
                }
            }
        }

        int communicableServersCount = 0;

        // Count servers that can communicate (in the same row or column)
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1) {
                    if (rowCounts[col] > 1 || colCounts[row] > 1) {
                        communicableServersCount++;
                    }
                }
            }
        }

        return communicableServersCount;
    }
}
