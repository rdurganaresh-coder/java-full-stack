package leetcode.arrays.lc_1036_escape_a_large_maze.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1036_EscapeALargeMaze}.
 * Problem: Escape a Large Maze - https://leetcode.com/problems/escape-a-large-maze/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1036_EscapeALargeMazeTest {

    private final Solution1036_EscapeALargeMaze solution = new Solution1036_EscapeALargeMaze();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  blocked = [[0,1],[1,0]], source = [0,0], target = [0,2]
        // Output: false
        int[][] blocked = new int[][]{{0, 1}, {1, 0}};
        int[] source = new int[]{0, 0};
        int[] target = new int[]{0, 2};
        boolean expected = false;

        boolean actual = solution.isEscapePossible(blocked, source, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  blocked = [], source = [0,0], target = [999999,999999]
        // Output: true
        int[][] blocked = new int[][]{};
        int[] source = new int[]{0, 0};
        int[] target = new int[]{999999, 999999};
        boolean expected = true;

        boolean actual = solution.isEscapePossible(blocked, source, target);

        assertEquals(expected, actual);
    }
}
