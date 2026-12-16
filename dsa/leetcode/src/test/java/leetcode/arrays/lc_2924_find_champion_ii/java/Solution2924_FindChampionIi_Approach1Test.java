package leetcode.arrays.lc_2924_find_champion_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2924_FindChampionIi_Approach1}.
 * Problem: Find Champion II - https://leetcode.com/problems/find-champion-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2924_FindChampionIi_Approach1Test {

    private final Solution2924_FindChampionIi_Approach1 solution = new Solution2924_FindChampionIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1],[1,2]]
        // Output: 0
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {1, 2}};
        int expected = 0;

        int actual = solution.findChampion(n, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[0,2],[1,3],[1,2]]
        // Output: -1
        int n = 4;
        int[][] edges = new int[][]{{0, 2}, {1, 3}, {1, 2}};
        int expected = -1;

        int actual = solution.findChampion(n, edges);

        assertEquals(expected, actual);
    }
}
