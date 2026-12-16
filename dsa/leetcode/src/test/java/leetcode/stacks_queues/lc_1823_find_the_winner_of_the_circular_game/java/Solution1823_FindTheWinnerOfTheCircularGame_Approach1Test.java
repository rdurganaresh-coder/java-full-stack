package leetcode.stacks_queues.lc_1823_find_the_winner_of_the_circular_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1823_FindTheWinnerOfTheCircularGame_Approach1}.
 * Problem: Find the Winner of the Circular Game - https://leetcode.com/problems/find-the-winner-of-the-circular-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1823_FindTheWinnerOfTheCircularGame_Approach1Test {

    private final Solution1823_FindTheWinnerOfTheCircularGame_Approach1 solution = new Solution1823_FindTheWinnerOfTheCircularGame_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, k = 2
        // Output: 3
        int n = 5;
        int k = 2;
        int expected = 3;

        int actual = solution.findTheWinner(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6, k = 5
        // Output: 1
        int n = 6;
        int k = 5;
        int expected = 1;

        int actual = solution.findTheWinner(n, k);

        assertEquals(expected, actual);
    }
}
