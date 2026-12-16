package leetcode.graphs.lc_3286_find_a_safe_walk_through_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3286_FindASafeWalkThroughAGrid_Approach3}.
 * Problem: Find a Safe Walk Through a Grid - https://leetcode.com/problems/find-a-safe-walk-through-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3286_FindASafeWalkThroughAGrid_Approach3Test {

    private final Solution3286_FindASafeWalkThroughAGrid_Approach3 solution = new Solution3286_FindASafeWalkThroughAGrid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]], health = 1
        // Output: true
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(0, 1, 0, 0, 0), List.of(0, 1, 0, 1, 0), List.of(0, 0, 0, 1, 0)));
        int health = 1;
        boolean expected = true;

        boolean actual = solution.findSafeWalk(grid, health);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]], health = 3
        // Output: false
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(0, 1, 1, 0, 0, 0), List.of(1, 0, 1, 0, 0, 0), List.of(0, 1, 1, 1, 0, 1), List.of(0, 0, 1, 0, 1, 0)));
        int health = 3;
        boolean expected = false;

        boolean actual = solution.findSafeWalk(grid, health);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5
        // Output: true
        List<List<Integer>> grid = new ArrayList<>(List.of(List.of(1, 1, 1), List.of(1, 0, 1), List.of(1, 1, 1)));
        int health = 5;
        boolean expected = true;

        boolean actual = solution.findSafeWalk(grid, health);

        assertEquals(expected, actual);
    }
}
