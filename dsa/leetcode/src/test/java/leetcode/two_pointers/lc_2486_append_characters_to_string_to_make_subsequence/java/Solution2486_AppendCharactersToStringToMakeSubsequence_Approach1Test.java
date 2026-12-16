package leetcode.two_pointers.lc_2486_append_characters_to_string_to_make_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1}.
 * Problem: Append Characters to String to Make Subsequence - https://leetcode.com/problems/append-characters-to-string-to-make-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1Test {

    private final Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1 solution = new Solution2486_AppendCharactersToStringToMakeSubsequence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "coaching", t = "coding"
        // Output: 4
        String s = "coaching";
        String t = "coding";
        int expected = 4;

        int actual = solution.appendCharacters(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde", t = "a"
        // Output: 0
        String s = "abcde";
        String t = "a";
        int expected = 0;

        int actual = solution.appendCharacters(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "z", t = "abcde"
        // Output: 5
        String s = "z";
        String t = "abcde";
        int expected = 5;

        int actual = solution.appendCharacters(s, t);

        assertEquals(expected, actual);
    }
}
