package leetcode.dp.lc_1025_divisor_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1025_DivisorGame_Approach1}.
 * Problem: Divisor Game - https://leetcode.com/problems/divisor-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1025_DivisorGame_Approach1Test {

    private final Solution1025_DivisorGame_Approach1 solution = new Solution1025_DivisorGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: true
        int n = 2;
        boolean expected = true;

        boolean actual = solution.divisorGame(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: false
        int n = 3;
        boolean expected = false;

        boolean actual = solution.divisorGame(n);

        assertEquals(expected, actual);
    }
}
