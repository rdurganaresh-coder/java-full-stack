package leetcode.dp.lc_1463_cherry_pickup_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1463_CherryPickupIi}.
 * Problem: Cherry Pickup II - https://leetcode.com/problems/cherry-pickup-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1463_CherryPickupIiTest {

    private final Solution1463_CherryPickupIi solution = new Solution1463_CherryPickupIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,1,1],[2,5,1],[1,5,5],[2,1,1]]
        // Output: 24
        int[][] grid = new int[][]{{3, 1, 1}, {2, 5, 1}, {1, 5, 5}, {2, 1, 1}};
        int expected = 24;

        int actual = solution.cherryPickup(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0,0,0,0,0,1],[2,0,0,0,0,3,0],[2,0,9,0,0,0,0],[0,3,0,5,4,0,0],[1,0,2,3,0,0,6]]
        // Output: 28
        int[][] grid = new int[][]{{1, 0, 0, 0, 0, 0, 1}, {2, 0, 0, 0, 0, 3, 0}, {2, 0, 9, 0, 0, 0, 0}, {0, 3, 0, 5, 4, 0, 0}, {1, 0, 2, 3, 0, 0, 6}};
        int expected = 28;

        int actual = solution.cherryPickup(grid);

        assertEquals(expected, actual);
    }
}
