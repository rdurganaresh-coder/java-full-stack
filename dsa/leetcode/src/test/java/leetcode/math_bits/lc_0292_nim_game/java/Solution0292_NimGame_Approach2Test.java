package leetcode.math_bits.lc_0292_nim_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0292_NimGame_Approach2}.
 * Problem: Nim Game - https://leetcode.com/problems/nim-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0292_NimGame_Approach2Test {

    private final Solution0292_NimGame_Approach2 solution = new Solution0292_NimGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: false
        int n = 4;
        boolean expected = false;

        boolean actual = solution.canWinNim(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.canWinNim(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2
        // Output: true
        int n = 2;
        boolean expected = true;

        boolean actual = solution.canWinNim(n);

        assertEquals(expected, actual);
    }
}
