package leetcode.strings.lc_2047_number_of_valid_words_in_a_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2047_NumberOfValidWordsInASentence}.
 * Problem: Number of Valid Words in a Sentence - https://leetcode.com/problems/number-of-valid-words-in-a-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2047_NumberOfValidWordsInASentenceTest {

    private final Solution2047_NumberOfValidWordsInASentence solution = new Solution2047_NumberOfValidWordsInASentence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "cat and  dog"
        // Output: 3
        String sentence = "cat and  dog";
        int expected = 3;

        int actual = solution.countValidWords(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "!this  1-s b8d!"
        // Output: 0
        String sentence = "!this  1-s b8d!";
        int expected = 0;

        int actual = solution.countValidWords(sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sentence = "alice and  bob are playing stone-game10"
        // Output: 5
        String sentence = "alice and  bob are playing stone-game10";
        int expected = 5;

        int actual = solution.countValidWords(sentence);

        assertEquals(expected, actual);
    }
}
