package leetcode.arrays.lc_2660_determine_the_winner_of_a_bowling_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2660_DetermineTheWinnerOfABowlingGame}.
 * Problem: Determine the Winner of a Bowling Game - https://leetcode.com/problems/determine-the-winner-of-a-bowling-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2660_DetermineTheWinnerOfABowlingGameTest {

    private final Solution2660_DetermineTheWinnerOfABowlingGame solution = new Solution2660_DetermineTheWinnerOfABowlingGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  player1 = [5,10,3,2], player2 = [6,5,7,3]
        // Output: 1
        int[] player1 = new int[]{5, 10, 3, 2};
        int[] player2 = new int[]{6, 5, 7, 3};
        int expected = 1;

        int actual = solution.isWinner(player1, player2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  player1 = [3,5,7,6], player2 = [8,10,10,2]
        // Output: 2
        int[] player1 = new int[]{3, 5, 7, 6};
        int[] player2 = new int[]{8, 10, 10, 2};
        int expected = 2;

        int actual = solution.isWinner(player1, player2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  player1 = [2,3], player2 = [4,1]
        // Output: 0
        int[] player1 = new int[]{2, 3};
        int[] player2 = new int[]{4, 1};
        int expected = 0;

        int actual = solution.isWinner(player1, player2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  player1 = [1,1,1,10,10,10,10], player2 = [10,10,10,10,1,1,1]
        // Output: 2
        int[] player1 = new int[]{1, 1, 1, 10, 10, 10, 10};
        int[] player2 = new int[]{10, 10, 10, 10, 1, 1, 1};
        int expected = 2;

        int actual = solution.isWinner(player1, player2);

        assertEquals(expected, actual);
    }
}
