package leetcode.strings.lc_3110_score_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3110_ScoreOfAString_Approach2}.
 * Problem: Score of a String - https://leetcode.com/problems/score-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3110_ScoreOfAString_Approach2Test {

    private final Solution3110_ScoreOfAString_Approach2 solution = new Solution3110_ScoreOfAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "hello"
        // Output: 13
        String s = "hello";
        int expected = 13;

        int actual = solution.scoreOfString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "zaz"
        // Output: 50
        String s = "zaz";
        int expected = 50;

        int actual = solution.scoreOfString(s);

        assertEquals(expected, actual);
    }
}
