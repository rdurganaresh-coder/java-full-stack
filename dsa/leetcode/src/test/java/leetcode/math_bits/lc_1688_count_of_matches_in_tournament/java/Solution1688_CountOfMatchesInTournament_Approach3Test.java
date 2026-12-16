package leetcode.math_bits.lc_1688_count_of_matches_in_tournament.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1688_CountOfMatchesInTournament_Approach3}.
 * Problem: Count of Matches in Tournament - https://leetcode.com/problems/count-of-matches-in-tournament/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1688_CountOfMatchesInTournament_Approach3Test {

    private final Solution1688_CountOfMatchesInTournament_Approach3 solution = new Solution1688_CountOfMatchesInTournament_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7
        // Output: 6
        int n = 7;
        int expected = 6;

        int actual = solution.numberOfMatches(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 14
        // Output: 13
        int n = 14;
        int expected = 13;

        int actual = solution.numberOfMatches(n);

        assertEquals(expected, actual);
    }
}
