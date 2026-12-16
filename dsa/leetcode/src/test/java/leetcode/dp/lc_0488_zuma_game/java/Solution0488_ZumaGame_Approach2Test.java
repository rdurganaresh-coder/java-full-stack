package leetcode.dp.lc_0488_zuma_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0488_ZumaGame_Approach2}.
 * Problem: Zuma Game - https://leetcode.com/problems/zuma-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0488_ZumaGame_Approach2Test {

    private final Solution0488_ZumaGame_Approach2 solution = new Solution0488_ZumaGame_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = "WRRBBW", hand = "RB"
        // Output: -1
        String board = "WRRBBW";
        String hand = "RB";
        int expected = -1;

        int actual = solution.findMinStep(board, hand);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = "WWRRBBWW", hand = "WRBRW"
        // Output: 2
        String board = "WWRRBBWW";
        String hand = "WRBRW";
        int expected = 2;

        int actual = solution.findMinStep(board, hand);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = "G", hand = "GGGGG"
        // Output: 2
        String board = "G";
        String hand = "GGGGG";
        int expected = 2;

        int actual = solution.findMinStep(board, hand);

        assertEquals(expected, actual);
    }
}
