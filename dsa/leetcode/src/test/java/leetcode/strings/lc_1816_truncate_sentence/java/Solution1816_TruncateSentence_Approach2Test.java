package leetcode.strings.lc_1816_truncate_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1816_TruncateSentence_Approach2}.
 * Problem: Truncate Sentence - https://leetcode.com/problems/truncate-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1816_TruncateSentence_Approach2Test {

    private final Solution1816_TruncateSentence_Approach2 solution = new Solution1816_TruncateSentence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "Hello how are you Contestant", k = 4
        // Output: "Hello how are you"
        String s = "Hello how are you Contestant";
        int k = 4;
        String expected = "Hello how are you";

        String actual = solution.truncateSentence(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "What is the solution to this problem", k = 4
        // Output: "What is the solution"
        String s = "What is the solution to this problem";
        int k = 4;
        String expected = "What is the solution";

        String actual = solution.truncateSentence(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "chopper is not a tanuki", k = 5
        // Output: "chopper is not a tanuki"
        String s = "chopper is not a tanuki";
        int k = 5;
        String expected = "chopper is not a tanuki";

        String actual = solution.truncateSentence(s, k);

        assertEquals(expected, actual);
    }
}
