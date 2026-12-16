package leetcode.arrays.lc_3238_find_the_number_of_winning_players.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3238_FindTheNumberOfWinningPlayers_Approach1}.
 * Problem: Find the Number of Winning Players - https://leetcode.com/problems/find-the-number-of-winning-players/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3238_FindTheNumberOfWinningPlayers_Approach1Test {

    private final Solution3238_FindTheNumberOfWinningPlayers_Approach1 solution = new Solution3238_FindTheNumberOfWinningPlayers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, pick = [[0,0],[1,0],[1,0],[2,1],[2,1],[2,0]]
        // Output: 2
        int n = 4;
        int[][] pick = new int[][]{{0, 0}, {1, 0}, {1, 0}, {2, 1}, {2, 1}, {2, 0}};
        int expected = 2;

        int actual = solution.winningPlayerCount(n, pick);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, pick = [[1,1],[1,2],[1,3],[1,4]]
        // Output: 0
        int n = 5;
        int[][] pick = new int[][]{{1, 1}, {1, 2}, {1, 3}, {1, 4}};
        int expected = 0;

        int actual = solution.winningPlayerCount(n, pick);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, pick = [[1,1],[2,4],[2,4],[2,4]]
        // Output: 1
        int n = 5;
        int[][] pick = new int[][]{{1, 1}, {2, 4}, {2, 4}, {2, 4}};
        int expected = 1;

        int actual = solution.winningPlayerCount(n, pick);

        assertEquals(expected, actual);
    }
}
