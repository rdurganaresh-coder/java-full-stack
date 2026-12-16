package leetcode.dp.lc_0799_champagne_tower.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0799_ChampagneTower_Approach2}.
 * Problem: Champagne Tower - https://leetcode.com/problems/champagne-tower/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0799_ChampagneTower_Approach2Test {

    private final Solution0799_ChampagneTower_Approach2 solution = new Solution0799_ChampagneTower_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  poured = 1, query_row = 1, query_glass = 1
        // Output: 0.00000
        int poured = 1;
        int query_row = 1;
        int query_glass = 1;
        double expected = 0.0;

        double actual = solution.champagneTower(poured, query_row, query_glass);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  poured = 2, query_row = 1, query_glass = 1
        // Output: 0.50000
        int poured = 2;
        int query_row = 1;
        int query_glass = 1;
        double expected = 0.5;

        double actual = solution.champagneTower(poured, query_row, query_glass);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  poured = 100000009, query_row = 33, query_glass = 17
        // Output: 1.00000
        int poured = 100000009;
        int query_row = 33;
        int query_glass = 17;
        double expected = 1.0;

        double actual = solution.champagneTower(poured, query_row, query_glass);

        assertEquals(expected, actual, 1e-5);
    }
}
