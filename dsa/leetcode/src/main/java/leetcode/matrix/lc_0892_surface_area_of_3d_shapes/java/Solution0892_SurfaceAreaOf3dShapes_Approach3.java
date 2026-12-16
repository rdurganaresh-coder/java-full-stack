package leetcode.matrix.lc_0892_surface_area_of_3d_shapes.java;

// Problem: Surface Area of 3D Shapes
// Approach 3/3: Surface Area of 3D Shapes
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
public class Solution0892_SurfaceAreaOf3dShapes_Approach3 {
    public int surfaceArea(int[][] grid) {
        int n = grid.length;
        int area = 0;

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] > 0) {
                    // Each cube has 6 faces, subtract 2 for each internal face (stacked cubes)
                    area += grid[i][j] * 6 - (grid[i][j] - 1) * 2;
                }

                // Subtract shared faces with neighbor above
                if (i > 0) {
                    area -= Math.min(grid[i][j], grid[i - 1][j]) * 2;
                }

                // Subtract shared faces with neighbor to the left
                if (j > 0) {
                    area -= Math.min(grid[i][j], grid[i][j - 1]) * 2;
                }
            }
        }

        return area;
    }
}
