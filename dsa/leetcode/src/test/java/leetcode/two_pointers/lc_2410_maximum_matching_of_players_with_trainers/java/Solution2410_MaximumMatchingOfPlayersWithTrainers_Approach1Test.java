package leetcode.two_pointers.lc_2410_maximum_matching_of_players_with_trainers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1}.
 * Problem: Maximum Matching of Players With Trainers - https://leetcode.com/problems/maximum-matching-of-players-with-trainers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1Test {

    private final Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1 solution = new Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  players = [4,7,9], trainers = [8,2,5,8]
        // Output: 2
        int[] players = new int[]{4, 7, 9};
        int[] trainers = new int[]{8, 2, 5, 8};
        int expected = 2;

        int actual = solution.matchPlayersAndTrainers(players, trainers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  players = [1,1,1], trainers = [10]
        // Output: 1
        int[] players = new int[]{1, 1, 1};
        int[] trainers = new int[]{10};
        int expected = 1;

        int actual = solution.matchPlayersAndTrainers(players, trainers);

        assertEquals(expected, actual);
    }
}
