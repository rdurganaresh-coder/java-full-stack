package leetcode.trees.lc_0850_rectangle_area_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0850_RectangleAreaIi_Approach1}.
 * Problem: Rectangle Area II - https://leetcode.com/problems/rectangle-area-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0850_RectangleAreaIi_Approach1Test {

    private final Solution0850_RectangleAreaIi_Approach1 solution = new Solution0850_RectangleAreaIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rectangles = [[0,0,2,2],[1,0,2,3],[1,0,3,1]]
        // Output: 6
        int[][] rectangles = new int[][]{{0, 0, 2, 2}, {1, 0, 2, 3}, {1, 0, 3, 1}};
        int expected = 6;

        int actual = solution.rectangleArea(rectangles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rectangles = [[0,0,1000000000,1000000000]]
        // Output: 49
        int[][] rectangles = new int[][]{{0, 0, 1000000000, 1000000000}};
        int expected = 49;

        int actual = solution.rectangleArea(rectangles);

        assertEquals(expected, actual);
    }
}
