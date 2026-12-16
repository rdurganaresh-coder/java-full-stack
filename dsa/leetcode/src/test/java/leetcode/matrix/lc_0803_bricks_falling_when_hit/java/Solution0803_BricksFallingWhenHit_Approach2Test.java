package leetcode.matrix.lc_0803_bricks_falling_when_hit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0803_BricksFallingWhenHit_Approach2}.
 * Problem: Bricks Falling When Hit - https://leetcode.com/problems/bricks-falling-when-hit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0803_BricksFallingWhenHit_Approach2Test {

    private final Solution0803_BricksFallingWhenHit_Approach2 solution = new Solution0803_BricksFallingWhenHit_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0,0,0],[1,1,1,0]], hits = [[1,0]]
        // Output: [2]
        int[][] grid = new int[][]{{1, 0, 0, 0}, {1, 1, 1, 0}};
        int[][] hits = new int[][]{{1, 0}};
        int[] expected = new int[]{2};

        int[] actual = solution.hitBricks(grid, hits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0],[1,1,0,0]], hits = [[1,1],[1,0]]
        // Output: [0,0]
        int[][] grid = new int[][]{{1, 0, 0, 0}, {1, 1, 0, 0}};
        int[][] hits = new int[][]{{1, 1}, {1, 0}};
        int[] expected = new int[]{0, 0};

        int[] actual = solution.hitBricks(grid, hits);

        assertArrayEquals(expected, actual);
    }
}
