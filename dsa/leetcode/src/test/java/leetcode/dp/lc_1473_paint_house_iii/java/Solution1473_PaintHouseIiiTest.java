package leetcode.dp.lc_1473_paint_house_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1473_PaintHouseIii}.
 * Problem: Paint House III - https://leetcode.com/problems/paint-house-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1473_PaintHouseIiiTest {

    private final Solution1473_PaintHouseIii solution = new Solution1473_PaintHouseIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  houses = [0,0,0,0,0], cost = [[1,10],[10,1],[10,1],[1,10],[5,1]], m = 5, n = 2, target = 3
        // Output: 9
        int[] houses = new int[]{0, 0, 0, 0, 0};
        int[][] cost = new int[][]{{1, 10}, {10, 1}, {10, 1}, {1, 10}, {5, 1}};
        int m = 5;
        int n = 2;
        int target = 3;
        int expected = 9;

        int actual = solution.minCost(houses, cost, m, n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  houses = [0,2,1,2,0], cost = [[1,10],[10,1],[10,1],[1,10],[5,1]], m = 5, n = 2, target = 3
        // Output: 11
        int[] houses = new int[]{0, 2, 1, 2, 0};
        int[][] cost = new int[][]{{1, 10}, {10, 1}, {10, 1}, {1, 10}, {5, 1}};
        int m = 5;
        int n = 2;
        int target = 3;
        int expected = 11;

        int actual = solution.minCost(houses, cost, m, n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  houses = [3,1,2,3], cost = [[1,1,1],[1,1,1],[1,1,1],[1,1,1]], m = 4, n = 3, target = 3
        // Output: -1
        int[] houses = new int[]{3, 1, 2, 3};
        int[][] cost = new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int m = 4;
        int n = 3;
        int target = 3;
        int expected = -1;

        int actual = solution.minCost(houses, cost, m, n, target);

        assertEquals(expected, actual);
    }
}
