package leetcode.dp.lc_1626_best_team_with_no_conflicts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1626_BestTeamWithNoConflicts}.
 * Problem: Best Team With No Conflicts - https://leetcode.com/problems/best-team-with-no-conflicts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1626_BestTeamWithNoConflictsTest {

    private final Solution1626_BestTeamWithNoConflicts solution = new Solution1626_BestTeamWithNoConflicts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  scores = [1,3,5,10,15], ages = [1,2,3,4,5]
        // Output: 34
        int[] scores = new int[]{1, 3, 5, 10, 15};
        int[] ages = new int[]{1, 2, 3, 4, 5};
        int expected = 34;

        int actual = solution.bestTeamScore(scores, ages);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  scores = [4,5,6,5], ages = [2,1,2,1]
        // Output: 16
        int[] scores = new int[]{4, 5, 6, 5};
        int[] ages = new int[]{2, 1, 2, 1};
        int expected = 16;

        int actual = solution.bestTeamScore(scores, ages);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  scores = [1,2,3,5], ages = [8,9,10,1]
        // Output: 6
        int[] scores = new int[]{1, 2, 3, 5};
        int[] ages = new int[]{8, 9, 10, 1};
        int expected = 6;

        int actual = solution.bestTeamScore(scores, ages);

        assertEquals(expected, actual);
    }
}
