package leetcode.arrays.lc_3175_find_the_first_player_to_win_k_games_in_a_row.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3175_FindTheFirstPlayerToWinKGamesInARow}.
 * Problem: Find The First Player to win K Games in a Row - https://leetcode.com/problems/find-the-first-player-to-win-k-games-in-a-row/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3175_FindTheFirstPlayerToWinKGamesInARowTest {

    private final Solution3175_FindTheFirstPlayerToWinKGamesInARow solution = new Solution3175_FindTheFirstPlayerToWinKGamesInARow();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  skills = [4,2,6,3,9], k = 2
        // Output: 2
        int[] skills = new int[]{4, 2, 6, 3, 9};
        int k = 2;
        int expected = 2;

        int actual = solution.findWinningPlayer(skills, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  skills = [2,5,4], k = 3
        // Output: 1
        int[] skills = new int[]{2, 5, 4};
        int k = 3;
        int expected = 1;

        int actual = solution.findWinningPlayer(skills, k);

        assertEquals(expected, actual);
    }
}
