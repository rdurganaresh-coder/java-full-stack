package leetcode.arrays.lc_2225_find_players_with_zero_or_one_losses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2225_FindPlayersWithZeroOrOneLosses}.
 * Problem: Find Players With Zero or One Losses - https://leetcode.com/problems/find-players-with-zero-or-one-losses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2225_FindPlayersWithZeroOrOneLossesTest {

    private final Solution2225_FindPlayersWithZeroOrOneLosses solution = new Solution2225_FindPlayersWithZeroOrOneLosses();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matches = [[1,3],[2,3],[3,6],[5,6],[5,7],[4,5],[4,8],[4,9],[10,4],[10,9]]
        // Output: [[1,2,10],[4,5,7,8]]
        int[][] matches = new int[][]{{1, 3}, {2, 3}, {3, 6}, {5, 6}, {5, 7}, {4, 5}, {4, 8}, {4, 9}, {10, 4}, {10, 9}};
        List<List<Integer>> expected = List.of(List.of(1, 2, 10), List.of(4, 5, 7, 8));

        List<List<Integer>> actual = solution.findWinners(matches);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matches = [[2,3],[1,3],[5,4],[6,4]]
        // Output: [[1,2,5,6],[]]
        int[][] matches = new int[][]{{2, 3}, {1, 3}, {5, 4}, {6, 4}};
        List<List<Integer>> expected = List.of(List.of(1, 2, 5, 6), List.of());

        List<List<Integer>> actual = solution.findWinners(matches);

        assertEquals(expected, actual);
    }
}
