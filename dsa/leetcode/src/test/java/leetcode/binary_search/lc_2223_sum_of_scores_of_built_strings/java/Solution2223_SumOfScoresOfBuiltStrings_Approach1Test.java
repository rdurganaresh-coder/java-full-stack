package leetcode.binary_search.lc_2223_sum_of_scores_of_built_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2223_SumOfScoresOfBuiltStrings_Approach1}.
 * Problem: Sum of Scores of Built Strings - https://leetcode.com/problems/sum-of-scores-of-built-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2223_SumOfScoresOfBuiltStrings_Approach1Test {

    private final Solution2223_SumOfScoresOfBuiltStrings_Approach1 solution = new Solution2223_SumOfScoresOfBuiltStrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "babab"
        // Output: 9
        String s = "babab";
        long expected = 9L;

        long actual = solution.sumScores(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "azbazbzaz"
        // Output: 14
        String s = "azbazbzaz";
        long expected = 14L;

        long actual = solution.sumScores(s);

        assertEquals(expected, actual);
    }
}
