package leetcode.matrix.lc_0909_snakes_and_ladders.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0909_SnakesAndLadders_Approach2}.
 * Problem: Snakes and Ladders - https://leetcode.com/problems/snakes-and-ladders/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0909_SnakesAndLadders_Approach2Test {

    private final Solution0909_SnakesAndLadders_Approach2 solution = new Solution0909_SnakesAndLadders_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = [[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,-1,-1,-1,-1,-1],[-1,35,-1,-1,13,-1],[-1,-1,-1,-1,-1,-1],[-1,15,-1,-1,-1,-1]]
        // Output: 4
        int[][] board = new int[][]{{-1, -1, -1, -1, -1, -1}, {-1, -1, -1, -1, -1, -1}, {-1, -1, -1, -1, -1, -1}, {-1, 35, -1, -1, 13, -1}, {-1, -1, -1, -1, -1, -1}, {-1, 15, -1, -1, -1, -1}};
        int expected = 4;

        int actual = solution.snakesAndLadders(board);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = [[-1,-1],[-1,3]]
        // Output: 1
        int[][] board = new int[][]{{-1, -1}, {-1, 3}};
        int expected = 1;

        int actual = solution.snakesAndLadders(board);

        assertEquals(expected, actual);
    }
}
