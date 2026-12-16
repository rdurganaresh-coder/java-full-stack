package leetcode.strings.lc_2828_check_if_a_string_is_an_acronym_of_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2828_CheckIfAStringIsAnAcronymOfWords}.
 * Problem: Check if a String Is an Acronym of Words - https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2828_CheckIfAStringIsAnAcronymOfWordsTest {

    private final Solution2828_CheckIfAStringIsAnAcronymOfWords solution = new Solution2828_CheckIfAStringIsAnAcronymOfWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["alice","bob","charlie"], s = "abc"
        // Output: true
        List<String> words = new ArrayList<>(List.of("alice", "bob", "charlie"));
        String s = "abc";
        boolean expected = true;

        boolean actual = solution.isAcronym(words, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["an","apple"], s = "a"
        // Output: false
        List<String> words = new ArrayList<>(List.of("an", "apple"));
        String s = "a";
        boolean expected = false;

        boolean actual = solution.isAcronym(words, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["never","gonna","give","up","on","you"], s = "ngguoy"
        // Output: true
        List<String> words = new ArrayList<>(List.of("never", "gonna", "give", "up", "on", "you"));
        String s = "ngguoy";
        boolean expected = true;

        boolean actual = solution.isAcronym(words, s);

        assertEquals(expected, actual);
    }
}
