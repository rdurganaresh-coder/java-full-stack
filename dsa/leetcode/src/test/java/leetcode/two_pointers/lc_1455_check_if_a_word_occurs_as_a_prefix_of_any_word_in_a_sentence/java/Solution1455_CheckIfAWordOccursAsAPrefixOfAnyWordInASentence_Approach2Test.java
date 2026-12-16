package leetcode.two_pointers.lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2}.
 * Problem: Check If a Word Occurs As a Prefix of Any Word in a Sentence - https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2Test {

    private final Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2 solution = new Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "i love eating burger", searchWord = "burg"
        // Output: 4
        String sentence = "i love eating burger";
        String searchWord = "burg";
        int expected = 4;

        int actual = solution.isPrefixOfWord(sentence, searchWord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "this problem is an easy problem", searchWord = "pro"
        // Output: 2
        String sentence = "this problem is an easy problem";
        String searchWord = "pro";
        int expected = 2;

        int actual = solution.isPrefixOfWord(sentence, searchWord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sentence = "i am tired", searchWord = "you"
        // Output: -1
        String sentence = "i am tired";
        String searchWord = "you";
        int expected = -1;

        int actual = solution.isPrefixOfWord(sentence, searchWord);

        assertEquals(expected, actual);
    }
}
