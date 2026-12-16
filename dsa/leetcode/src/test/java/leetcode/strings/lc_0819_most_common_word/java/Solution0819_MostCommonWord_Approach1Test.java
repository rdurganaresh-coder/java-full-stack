package leetcode.strings.lc_0819_most_common_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0819_MostCommonWord_Approach1}.
 * Problem: Most Common Word - https://leetcode.com/problems/most-common-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0819_MostCommonWord_Approach1Test {

    private final Solution0819_MostCommonWord_Approach1 solution = new Solution0819_MostCommonWord_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.", banned = ["hit"]
        // Output: "ball"
        String paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.";
        String[] banned = new String[]{"hit"};
        String expected = "ball";

        String actual = solution.mostCommonWord(paragraph, banned);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  paragraph = "a.", banned = []
        // Output: "a"
        String paragraph = "a.";
        String[] banned = new String[]{};
        String expected = "a";

        String actual = solution.mostCommonWord(paragraph, banned);

        assertEquals(expected, actual);
    }
}
