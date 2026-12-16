package leetcode.strings.lc_1967_number_of_strings_that_appear_as_substrings_in_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3}.
 * Problem: Number of Strings That Appear as Substrings in Word - https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3Test {

    private final Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3 solution = new Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  patterns = ["a","abc","bc","d"], word = "abc"
        // Output: 3
        String[] patterns = new String[]{"a", "abc", "bc", "d"};
        String word = "abc";
        int expected = 3;

        int actual = solution.numOfStrings(patterns, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  patterns = ["a","b","c"], word = "aaaaabbbbb"
        // Output: 2
        String[] patterns = new String[]{"a", "b", "c"};
        String word = "aaaaabbbbb";
        int expected = 2;

        int actual = solution.numOfStrings(patterns, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  patterns = ["a","a","a"], word = "ab"
        // Output: 3
        String[] patterns = new String[]{"a", "a", "a"};
        String word = "ab";
        int expected = 3;

        int actual = solution.numOfStrings(patterns, word);

        assertEquals(expected, actual);
    }
}
