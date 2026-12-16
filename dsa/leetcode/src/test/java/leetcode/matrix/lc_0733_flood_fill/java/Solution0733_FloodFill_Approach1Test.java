package leetcode.matrix.lc_0733_flood_fill.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0733_FloodFill_Approach1}.
 * Problem: Flood Fill - https://leetcode.com/problems/flood-fill/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0733_FloodFill_Approach1Test {

    private final Solution0733_FloodFill_Approach1 solution = new Solution0733_FloodFill_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  image = [[1,1,1],[1,1,0],[1,0,1]], sr = 1, sc = 1, color = 2
        // Output: [[2,2,2],[2,2,0],[2,0,1]]
        int[][] image = new int[][]{{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int sr = 1;
        int sc = 1;
        int newColor = 2;
        int[][] expected = new int[][]{{2, 2, 2}, {2, 2, 0}, {2, 0, 1}};

        int[][] actual = solution.floodFill(image, sr, sc, newColor);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  image = [[0,0,0],[0,0,0]], sr = 0, sc = 0, color = 0
        // Output: [[0,0,0],[0,0,0]]
        int[][] image = new int[][]{{0, 0, 0}, {0, 0, 0}};
        int sr = 0;
        int sc = 0;
        int newColor = 0;
        int[][] expected = new int[][]{{0, 0, 0}, {0, 0, 0}};

        int[][] actual = solution.floodFill(image, sr, sc, newColor);

        assertArrayEquals(expected, actual);
    }
}
