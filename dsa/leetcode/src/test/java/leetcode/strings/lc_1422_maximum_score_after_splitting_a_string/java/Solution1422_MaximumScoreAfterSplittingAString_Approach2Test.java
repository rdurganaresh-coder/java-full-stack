package leetcode.strings.lc_1422_maximum_score_after_splitting_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1422_MaximumScoreAfterSplittingAString_Approach2}.
 * Problem: Maximum Score After Splitting a String - https://leetcode.com/problems/maximum-score-after-splitting-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1422_MaximumScoreAfterSplittingAString_Approach2Test {

    private final Solution1422_MaximumScoreAfterSplittingAString_Approach2 solution = new Solution1422_MaximumScoreAfterSplittingAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "011101"
        // Output: 5
        String s = "011101";
        int expected = 5;

        int actual = solution.maxScore(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "00111"
        // Output: 5
        String s = "00111";
        int expected = 5;

        int actual = solution.maxScore(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1111"
        // Output: 3
        String s = "1111";
        int expected = 3;

        int actual = solution.maxScore(s);

        assertEquals(expected, actual);
    }
}
