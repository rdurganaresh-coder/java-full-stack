package leetcode.math_bits.lc_3222_find_the_winning_player_in_coin_game.java;

// Problem: Find the Winning Player in Coin Game
// Approach 1/3: JAVA || SIMPLE APPROACH 🚀|| EASY TO UNDERSTAND✅ || 0MS || BEATS 100 %💯
// Source: https://leetcode.com/problems/find-the-winning-player-in-coin-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3222 - Find the Winning Player in Coin Game (Easy)
 *
 * You are given two positive integers x and y, denoting the number of coins with values 75 and 10 respectively.
 *
 * Alice and Bob are playing a game. Each turn, starting with Alice, the player must pick up coins with a
 * total value 115. If the player is unable to do so, they lose the game.
 *
 * Return the name of the player who wins the game if both players play optimally.
 *
 * Example 1:
 *
 * Input: x = 2, y = 7
 *
 * Output: "Alice"
 *
 * Explanation:
 *
 * The game ends in a single turn:
 *
 * - Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.
 *
 * Example 2:
 *
 * Input: x = 4, y = 11
 *
 * Output: "Bob"
 *
 * Explanation:
 *
 * The game ends in 2 turns:
 *
 * - Alice picks 1 coin with a value of 75 and 4 coins with a value of 10.
 *
 * - Bob picks 1 coin with a value of 75 and 4 coins with a value of 10.
 *
 * Constraints:
 *
 * - 1 <= x, y <= 100
 */
public class Solution3222_FindTheWinningPlayerInCoinGame_Approach1 {
    public String winningPlayer(int x, int y) {
        int player = 1;
        while(x >= 1 && y >= 4)
        {
            player = player == 1 ? 2 : 1;
            x -= 1;
            y-=4;
        }
        return player == 1 ? "Bob" : "Alice";
    }
}
