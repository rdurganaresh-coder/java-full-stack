package leetcode.math_bits.lc_3222_find_the_winning_player_in_coin_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3222_FindTheWinningPlayerInCoinGame_Approach1}.
 * Problem: Find the Winning Player in Coin Game - https://leetcode.com/problems/find-the-winning-player-in-coin-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3222_FindTheWinningPlayerInCoinGame_Approach1Test {

    private final Solution3222_FindTheWinningPlayerInCoinGame_Approach1 solution = new Solution3222_FindTheWinningPlayerInCoinGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 2, y = 7
        // Output: "Alice"
        int x = 2;
        int y = 7;
        String expected = "Alice";

        String actual = solution.winningPlayer(x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 4, y = 11
        // Output: "Bob"
        int x = 4;
        int y = 11;
        String expected = "Bob";

        String actual = solution.winningPlayer(x, y);

        assertEquals(expected, actual);
    }
}
