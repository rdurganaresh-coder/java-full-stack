package leetcode.matrix.lc_0883_projection_area_of_3d_shapes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0883_ProjectionAreaOf3dShapes_Approach2}.
 * Problem: Projection Area of 3D Shapes - https://leetcode.com/problems/projection-area-of-3d-shapes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0883_ProjectionAreaOf3dShapes_Approach2Test {

    private final Solution0883_ProjectionAreaOf3dShapes_Approach2 solution = new Solution0883_ProjectionAreaOf3dShapes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2],[3,4]]
        // Output: 17
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        int expected = 17;

        int actual = solution.projectionArea(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[2]]
        // Output: 5
        int[][] grid = new int[][]{{2}};
        int expected = 5;

        int actual = solution.projectionArea(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,0],[0,2]]
        // Output: 8
        int[][] grid = new int[][]{{1, 0}, {0, 2}};
        int expected = 8;

        int actual = solution.projectionArea(grid);

        assertEquals(expected, actual);
    }
}
