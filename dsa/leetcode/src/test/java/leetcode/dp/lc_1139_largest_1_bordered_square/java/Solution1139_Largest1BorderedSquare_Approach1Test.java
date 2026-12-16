package leetcode.dp.lc_1139_largest_1_bordered_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1139_Largest1BorderedSquare_Approach1}.
 * Problem: Largest 1-Bordered Square - https://leetcode.com/problems/largest-1-bordered-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1139_Largest1BorderedSquare_Approach1Test {

    private final Solution1139_Largest1BorderedSquare_Approach1 solution = new Solution1139_Largest1BorderedSquare_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1,1],[1,0,1],[1,1,1]]
        // Output: 9
        int[][] grid = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int expected = 9;

        int actual = solution.largest1BorderedSquare(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,0,0]]
        // Output: 1
        int[][] grid = new int[][]{{1, 1, 0, 0}};
        int expected = 1;

        int actual = solution.largest1BorderedSquare(grid);

        assertEquals(expected, actual);
    }
}
