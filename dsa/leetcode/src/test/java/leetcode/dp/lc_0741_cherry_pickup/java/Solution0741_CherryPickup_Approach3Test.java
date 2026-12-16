package leetcode.dp.lc_0741_cherry_pickup.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0741_CherryPickup_Approach3}.
 * Problem: Cherry Pickup - https://leetcode.com/problems/cherry-pickup/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0741_CherryPickup_Approach3Test {

    private final Solution0741_CherryPickup_Approach3 solution = new Solution0741_CherryPickup_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,-1],[1,0,-1],[1,1,1]]
        // Output: 5
        int[][] grid = new int[][]{{0, 1, -1}, {1, 0, -1}, {1, 1, 1}};
        int expected = 5;

        int actual = solution.cherryPickup(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,-1],[1,-1,1],[-1,1,1]]
        // Output: 0
        int[][] grid = new int[][]{{1, 1, -1}, {1, -1, 1}, {-1, 1, 1}};
        int expected = 0;

        int actual = solution.cherryPickup(grid);

        assertEquals(expected, actual);
    }
}
