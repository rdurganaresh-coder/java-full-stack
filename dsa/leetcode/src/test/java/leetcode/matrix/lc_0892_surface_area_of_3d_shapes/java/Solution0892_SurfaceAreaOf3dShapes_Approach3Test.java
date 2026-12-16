package leetcode.matrix.lc_0892_surface_area_of_3d_shapes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0892_SurfaceAreaOf3dShapes_Approach3}.
 * Problem: Surface Area of 3D Shapes - https://leetcode.com/problems/surface-area-of-3d-shapes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0892_SurfaceAreaOf3dShapes_Approach3Test {

    private final Solution0892_SurfaceAreaOf3dShapes_Approach3 solution = new Solution0892_SurfaceAreaOf3dShapes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2],[3,4]]
        // Output: 34
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        int expected = 34;

        int actual = solution.surfaceArea(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,1],[1,0,1],[1,1,1]]
        // Output: 32
        int[][] grid = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int expected = 32;

        int actual = solution.surfaceArea(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[2,2,2],[2,1,2],[2,2,2]]
        // Output: 46
        int[][] grid = new int[][]{{2, 2, 2}, {2, 1, 2}, {2, 2, 2}};
        int expected = 46;

        int actual = solution.surfaceArea(grid);

        assertEquals(expected, actual);
    }
}
