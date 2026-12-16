package leetcode.matrix.lc_3195_find_the_minimum_area_to_cover_all_ones_i.java;

// Problem: Find the Minimum Area to Cover All Ones I
// Approach 3/3: simple
// Source: https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3195 - Find the Minimum Area to Cover All Ones I (Medium)
 *
 * You are given a 2D binary array grid. Find a rectangle with horizontal and vertical sides with the
 * smallest area, such that all the 1's in grid lie inside this rectangle.
 *
 * Return the minimum possible area of the rectangle.
 *
 * Example 1:
 *
 * Input: grid = [[0,1,0],[1,0,1]]
 *
 * Output: 6
 *
 * Explanation:
 *
 * The smallest rectangle has a height of 2 and a width of 3, so it has an area of 2 * 3 = 6.
 *
 * Example 2:
 *
 * Input: grid = [[1,0],[0,0]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The smallest rectangle has both height and width 1, so its area is 1 * 1 = 1.
 *
 * Constraints:
 *
 * - 1 <= grid.length, grid[i].length <= 1000
 *
 * - grid[i][j] is either 0 or 1.
 *
 * - The input is generated such that there is at least one 1 in grid.
 */
public class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3 {
    public int minimumArea(int[][] grid) {
        int n=grid.length;
        int m= grid[0].length;

        int sr=n-1,er=0,sc=m-1,ec=0;

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid[i][j]==1) {
                    sr=Math.min(sr,i);
                    er=Math.max(er,i);

                    sc=Math.min(sc,j);
                    ec=Math.max(ec,j);
                }
            }
        }

        int height=er-sr+1;
        int breadth=ec-sc+1;

        return height*breadth;

    }
}
