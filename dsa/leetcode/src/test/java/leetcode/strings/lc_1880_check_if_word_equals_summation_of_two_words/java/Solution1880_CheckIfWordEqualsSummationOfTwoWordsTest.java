package leetcode.strings.lc_1880_check_if_word_equals_summation_of_two_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1880_CheckIfWordEqualsSummationOfTwoWords}.
 * Problem: Check if Word Equals Summation of Two Words - https://leetcode.com/problems/check-if-word-equals-summation-of-two-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1880_CheckIfWordEqualsSummationOfTwoWordsTest {

    private final Solution1880_CheckIfWordEqualsSummationOfTwoWords solution = new Solution1880_CheckIfWordEqualsSummationOfTwoWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  firstWord = "acb", secondWord = "cba", targetWord = "cdb"
        // Output: true
        String firstWord = "acb";
        String secondWord = "cba";
        String targetWord = "cdb";
        boolean expected = true;

        boolean actual = solution.isSumEqual(firstWord, secondWord, targetWord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  firstWord = "aaa", secondWord = "a", targetWord = "aab"
        // Output: false
        String firstWord = "aaa";
        String secondWord = "a";
        String targetWord = "aab";
        boolean expected = false;

        boolean actual = solution.isSumEqual(firstWord, secondWord, targetWord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  firstWord = "aaa", secondWord = "a", targetWord = "aaaa"
        // Output: true
        String firstWord = "aaa";
        String secondWord = "a";
        String targetWord = "aaaa";
        boolean expected = true;

        boolean actual = solution.isSumEqual(firstWord, secondWord, targetWord);

        assertEquals(expected, actual);
    }
}
