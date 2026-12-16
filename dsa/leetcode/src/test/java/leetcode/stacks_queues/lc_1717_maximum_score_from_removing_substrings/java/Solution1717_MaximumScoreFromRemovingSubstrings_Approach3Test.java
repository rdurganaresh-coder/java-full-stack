package leetcode.stacks_queues.lc_1717_maximum_score_from_removing_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1717_MaximumScoreFromRemovingSubstrings_Approach3}.
 * Problem: Maximum Score From Removing Substrings - https://leetcode.com/problems/maximum-score-from-removing-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1717_MaximumScoreFromRemovingSubstrings_Approach3Test {

    private final Solution1717_MaximumScoreFromRemovingSubstrings_Approach3 solution = new Solution1717_MaximumScoreFromRemovingSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cdbcbbaaabab", x = 4, y = 5
        // Output: 19
        String s = "cdbcbbaaabab";
        int x = 4;
        int y = 5;
        int expected = 19;

        int actual = solution.maximumGain(s, x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabbaaxybbaabb", x = 5, y = 4
        // Output: 20
        String s = "aabbaaxybbaabb";
        int x = 5;
        int y = 4;
        int expected = 20;

        int actual = solution.maximumGain(s, x, y);

        assertEquals(expected, actual);
    }
}
