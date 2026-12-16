package leetcode.dp.lc_1659_maximize_grid_happiness.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1659_MaximizeGridHappiness_Approach1}.
 * Problem: Maximize Grid Happiness - https://leetcode.com/problems/maximize-grid-happiness/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1659_MaximizeGridHappiness_Approach1Test {

    private final Solution1659_MaximizeGridHappiness_Approach1 solution = new Solution1659_MaximizeGridHappiness_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
        // Output: 240
        int m = 2;
        int n = 3;
        int introvertsCount = 1;
        int extrovertsCount = 2;
        int expected = 240;

        int actual = solution.getMaxGridHappiness(m, n, introvertsCount, extrovertsCount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
        // Output: 260
        int m = 3;
        int n = 1;
        int introvertsCount = 2;
        int extrovertsCount = 1;
        int expected = 260;

        int actual = solution.getMaxGridHappiness(m, n, introvertsCount, extrovertsCount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
        // Output: 240
        int m = 2;
        int n = 2;
        int introvertsCount = 4;
        int extrovertsCount = 0;
        int expected = 240;

        int actual = solution.getMaxGridHappiness(m, n, introvertsCount, extrovertsCount);

        assertEquals(expected, actual);
    }
}
