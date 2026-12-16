package leetcode.two_pointers.lc_0151_reverse_words_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0151_ReverseWordsInAString}.
 * Problem: Reverse Words in a String - https://leetcode.com/problems/reverse-words-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0151_ReverseWordsInAStringTest {

    private final Solution0151_ReverseWordsInAString solution = new Solution0151_ReverseWordsInAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "the sky is blue"
        // Output: "blue is sky the"
        String s = "the sky is blue";
        String expected = "blue is sky the";

        String actual = solution.reverseWords(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "  hello world  "
        // Output: "world hello"
        String s = "  hello world  ";
        String expected = "world hello";

        String actual = solution.reverseWords(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "a good   example"
        // Output: "example good a"
        String s = "a good   example";
        String expected = "example good a";

        String actual = solution.reverseWords(s);

        assertEquals(expected, actual);
    }
}
