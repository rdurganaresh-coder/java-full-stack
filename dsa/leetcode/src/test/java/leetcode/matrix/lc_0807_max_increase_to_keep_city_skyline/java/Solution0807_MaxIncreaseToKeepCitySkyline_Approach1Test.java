package leetcode.matrix.lc_0807_max_increase_to_keep_city_skyline.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0807_MaxIncreaseToKeepCitySkyline_Approach1}.
 * Problem: Max Increase to Keep City Skyline - https://leetcode.com/problems/max-increase-to-keep-city-skyline/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0807_MaxIncreaseToKeepCitySkyline_Approach1Test {

    private final Solution0807_MaxIncreaseToKeepCitySkyline_Approach1 solution = new Solution0807_MaxIncreaseToKeepCitySkyline_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,0,8,4],[2,4,5,7],[9,2,6,3],[0,3,1,0]]
        // Output: 35
        int[][] grid = new int[][]{{3, 0, 8, 4}, {2, 4, 5, 7}, {9, 2, 6, 3}, {0, 3, 1, 0}};
        int expected = 35;

        int actual = solution.maxIncreaseKeepingSkyline(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0,0],[0,0,0],[0,0,0]]
        // Output: 0
        int[][] grid = new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};
        int expected = 0;

        int actual = solution.maxIncreaseKeepingSkyline(grid);

        assertEquals(expected, actual);
    }
}
