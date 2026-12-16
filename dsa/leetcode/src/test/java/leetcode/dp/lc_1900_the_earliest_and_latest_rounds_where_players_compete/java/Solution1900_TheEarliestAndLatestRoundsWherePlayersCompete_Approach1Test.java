package leetcode.dp.lc_1900_the_earliest_and_latest_rounds_where_players_compete.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1}.
 * Problem: The Earliest and Latest Rounds Where Players Compete - https://leetcode.com/problems/the-earliest-and-latest-rounds-where-players-compete/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1Test {

    private final Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1 solution = new Solution1900_TheEarliestAndLatestRoundsWherePlayersCompete_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 11, firstPlayer = 2, secondPlayer = 4
        // Output: [3,4]
        int n = 11;
        int firstPlayer = 2;
        int secondPlayer = 4;
        int[] expected = new int[]{3, 4};

        int[] actual = solution.earliestAndLatest(n, firstPlayer, secondPlayer);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, firstPlayer = 1, secondPlayer = 5
        // Output: [1,1]
        int n = 5;
        int firstPlayer = 1;
        int secondPlayer = 5;
        int[] expected = new int[]{1, 1};

        int[] actual = solution.earliestAndLatest(n, firstPlayer, secondPlayer);

        assertArrayEquals(expected, actual);
    }
}
