package leetcode.matrix.lc_0892_surface_area_of_3d_shapes.java;

// Problem: Surface Area of 3D Shapes
// Approach 2/3: Beginner friendly || Easy to undertstand
// Source: https://leetcode.com/problems/surface-area-of-3d-shapes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #892 - Surface Area of 3D Shapes (Easy)
 *
 * You are given an n x n grid where you have placed some 1 x 1 x 1 cubes. Each value v = grid[i][j]
 * represents a tower of v cubes placed on top of cell (i, j).
 *
 * After placing these cubes, you have decided to glue any directly adjacent cubes to each other, forming
 * several irregular 3D shapes.
 *
 * Return the total surface area of the resulting shapes.
 *
 * Note: The bottom face of each shape counts toward its surface area.
 *
 * Example 1:
 *
 * Input: grid = [[1,2],[3,4]]
 * Output: 34
 *
 * Example 2:
 *
 * Input: grid = [[1,1,1],[1,0,1],[1,1,1]]
 * Output: 32
 *
 * Example 3:
 *
 * Input: grid = [[2,2,2],[2,1,2],[2,2,2]]
 * Output: 46
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 1 <= n <= 50
 *
 * - 0 <= grid[i][j] <= 50
 */
public class Solution0892_SurfaceAreaOf3dShapes_Approach2 {
    public int surfaceArea(int[][] grid) {
        int surfaceArea = 0;
        //total area including faces that r hidden
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                int height = grid[i][j];

                //when height = 0
                if(height == 0) continue;
                surfaceArea += 4 * height + 2;

                //touching cube pairs
                if(j + 1 < grid[0].length){
                    int right = grid[i][j + 1];
                    surfaceArea -= 2 * Math.min(height, right);
                }

                //Down/Bottom neighbor
                if(i + 1 < grid.length){
                     int down = grid[i + 1][j];
                     surfaceArea -= 2 * Math.min(height, down);
                }
            }
        }
        return surfaceArea;
    }
}
