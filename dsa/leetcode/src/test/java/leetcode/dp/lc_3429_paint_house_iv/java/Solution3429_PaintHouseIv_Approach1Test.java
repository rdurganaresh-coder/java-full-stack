package leetcode.dp.lc_3429_paint_house_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3429_PaintHouseIv_Approach1}.
 * Problem: Paint House IV - https://leetcode.com/problems/paint-house-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3429_PaintHouseIv_Approach1Test {

    private final Solution3429_PaintHouseIv_Approach1 solution = new Solution3429_PaintHouseIv_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, cost = [[3,5,7],[6,2,9],[4,8,1],[7,3,5]]
        // Output: 9
        int n = 4;
        int[][] cost = new int[][]{{3, 5, 7}, {6, 2, 9}, {4, 8, 1}, {7, 3, 5}};
        long expected = 9L;

        long actual = solution.minCost(n, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, cost = [[2,4,6],[5,3,8],[7,1,9],[4,6,2],[3,5,7],[8,2,4]]
        // Output: 18
        int n = 6;
        int[][] cost = new int[][]{{2, 4, 6}, {5, 3, 8}, {7, 1, 9}, {4, 6, 2}, {3, 5, 7}, {8, 2, 4}};
        long expected = 18L;

        long actual = solution.minCost(n, cost);

        assertEquals(expected, actual);
    }
}
