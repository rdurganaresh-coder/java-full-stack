package leetcode.matrix.lc_2923_find_champion_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2923_FindChampionI_Approach2}.
 * Problem: Find Champion I - https://leetcode.com/problems/find-champion-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2923_FindChampionI_Approach2Test {

    private final Solution2923_FindChampionI_Approach2 solution = new Solution2923_FindChampionI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1],[0,0]]
        // Output: 0
        int[][] grid = new int[][]{{0, 1}, {0, 0}};
        int expected = 0;

        int actual = solution.findChampion(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,1],[1,0,1],[0,0,0]]
        // Output: 1
        int[][] grid = new int[][]{{0, 0, 1}, {1, 0, 1}, {0, 0, 0}};
        int expected = 1;

        int actual = solution.findChampion(grid);

        assertEquals(expected, actual);
    }
}
