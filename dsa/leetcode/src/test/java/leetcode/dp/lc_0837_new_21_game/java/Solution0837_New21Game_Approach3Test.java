package leetcode.dp.lc_0837_new_21_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0837_New21Game_Approach3}.
 * Problem: New 21 Game - https://leetcode.com/problems/new-21-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0837_New21Game_Approach3Test {

    private final Solution0837_New21Game_Approach3 solution = new Solution0837_New21Game_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, k = 1, maxPts = 10
        // Output: 1.00000
        int N = 10;
        int K = 1;
        int maxPts = 10;
        double expected = 1.0;

        double actual = solution.new21Game(N, K, maxPts);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, k = 1, maxPts = 10
        // Output: 0.60000
        int N = 6;
        int K = 1;
        int maxPts = 10;
        double expected = 0.6;

        double actual = solution.new21Game(N, K, maxPts);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 21, k = 17, maxPts = 10
        // Output: 0.73278
        int N = 21;
        int K = 17;
        int maxPts = 10;
        double expected = 0.73278;

        double actual = solution.new21Game(N, K, maxPts);

        assertEquals(expected, actual, 1e-5);
    }
}
