package leetcode.strings.lc_1451_rearrange_words_in_a_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1451_RearrangeWordsInASentence}.
 * Problem: Rearrange Words in a Sentence - https://leetcode.com/problems/rearrange-words-in-a-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1451_RearrangeWordsInASentenceTest {

    private final Solution1451_RearrangeWordsInASentence solution = new Solution1451_RearrangeWordsInASentence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "Leetcode is cool"
        // Output: "Is cool leetcode"
        String text = "Leetcode is cool";
        String expected = "Is cool leetcode";

        String actual = solution.arrangeWords(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "Keep calm and code on"
        // Output: "On and keep calm code"
        String text = "Keep calm and code on";
        String expected = "On and keep calm code";

        String actual = solution.arrangeWords(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text = "To be or not to be"
        // Output: "To be or to be not"
        String text = "To be or not to be";
        String expected = "To be or to be not";

        String actual = solution.arrangeWords(text);

        assertEquals(expected, actual);
    }
}
