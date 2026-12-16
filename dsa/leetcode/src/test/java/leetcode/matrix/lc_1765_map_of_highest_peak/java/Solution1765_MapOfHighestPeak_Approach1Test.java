package leetcode.matrix.lc_1765_map_of_highest_peak.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1765_MapOfHighestPeak_Approach1}.
 * Problem: Map of Highest Peak - https://leetcode.com/problems/map-of-highest-peak/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1765_MapOfHighestPeak_Approach1Test {

    private final Solution1765_MapOfHighestPeak_Approach1 solution = new Solution1765_MapOfHighestPeak_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  isWater = [[0,1],[0,0]]
        // Output: [[1,0],[2,1]]
        int[][] isWater = new int[][]{{0, 1}, {0, 0}};
        int[][] expected = new int[][]{{1, 0}, {2, 1}};

        int[][] actual = solution.highestPeak(isWater);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  isWater = [[0,0,1],[1,0,0],[0,0,0]]
        // Output: [[1,1,0],[0,1,1],[1,2,2]]
        int[][] isWater = new int[][]{{0, 0, 1}, {1, 0, 0}, {0, 0, 0}};
        int[][] expected = new int[][]{{1, 1, 0}, {0, 1, 1}, {1, 2, 2}};

        int[][] actual = solution.highestPeak(isWater);

        assertArrayEquals(expected, actual);
    }
}
