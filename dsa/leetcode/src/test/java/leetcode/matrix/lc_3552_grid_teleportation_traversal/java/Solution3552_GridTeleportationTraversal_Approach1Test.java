package leetcode.matrix.lc_3552_grid_teleportation_traversal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3552_GridTeleportationTraversal_Approach1}.
 * Problem: Grid Teleportation Traversal - https://leetcode.com/problems/grid-teleportation-traversal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3552_GridTeleportationTraversal_Approach1Test {

    private final Solution3552_GridTeleportationTraversal_Approach1 solution = new Solution3552_GridTeleportationTraversal_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = ["A..",".A.","..."]
        // Output: 2
        String[] matrix = new String[]{"A..", ".A.", "..."};
        int expected = 2;

        int actual = solution.minMoves(matrix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [".#...",".#.#.",".#.#.","...#."]
        // Output: 13
        String[] matrix = new String[]{".#...", ".#.#.", ".#.#.", "...#."};
        int expected = 13;

        int actual = solution.minMoves(matrix);

        assertEquals(expected, actual);
    }
}
