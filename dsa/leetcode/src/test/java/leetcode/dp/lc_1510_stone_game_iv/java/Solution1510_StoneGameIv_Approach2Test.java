package leetcode.dp.lc_1510_stone_game_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1510_StoneGameIv_Approach2}.
 * Problem: Stone Game IV - https://leetcode.com/problems/stone-game-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1510_StoneGameIv_Approach2Test {

    private final Solution1510_StoneGameIv_Approach2 solution = new Solution1510_StoneGameIv_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.winnerSquareGame(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: false
        int n = 2;
        boolean expected = false;

        boolean actual = solution.winnerSquareGame(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4
        // Output: true
        int n = 4;
        boolean expected = true;

        boolean actual = solution.winnerSquareGame(n);

        assertEquals(expected, actual);
    }
}
