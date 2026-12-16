package leetcode.strings.lc_1366_rank_teams_by_votes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1366_RankTeamsByVotes}.
 * Problem: Rank Teams by Votes - https://leetcode.com/problems/rank-teams-by-votes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1366_RankTeamsByVotesTest {

    private final Solution1366_RankTeamsByVotes solution = new Solution1366_RankTeamsByVotes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  votes = ["ABC","ACB","ABC","ACB","ACB"]
        // Output: "ACB"
        String[] votes = new String[]{"ABC", "ACB", "ABC", "ACB", "ACB"};
        String expected = "ACB";

        String actual = solution.rankTeams(votes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  votes = ["WXYZ","XYZW"]
        // Output: "XWYZ"
        String[] votes = new String[]{"WXYZ", "XYZW"};
        String expected = "XWYZ";

        String actual = solution.rankTeams(votes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  votes = ["ZMNAGUEDSJYLBOPHRQICWFXTVK"]
        // Output: "ZMNAGUEDSJYLBOPHRQICWFXTVK"
        String[] votes = new String[]{"ZMNAGUEDSJYLBOPHRQICWFXTVK"};
        String expected = "ZMNAGUEDSJYLBOPHRQICWFXTVK";

        String actual = solution.rankTeams(votes);

        assertEquals(expected, actual);
    }
}
