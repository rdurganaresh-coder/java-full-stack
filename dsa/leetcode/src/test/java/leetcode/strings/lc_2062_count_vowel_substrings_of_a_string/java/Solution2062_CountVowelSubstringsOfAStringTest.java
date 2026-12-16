package leetcode.strings.lc_2062_count_vowel_substrings_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2062_CountVowelSubstringsOfAString}.
 * Problem: Count Vowel Substrings of a String - https://leetcode.com/problems/count-vowel-substrings-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2062_CountVowelSubstringsOfAStringTest {

    private final Solution2062_CountVowelSubstringsOfAString solution = new Solution2062_CountVowelSubstringsOfAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aeiouu"
        // Output: 2
        String word = "aeiouu";
        int expected = 2;

        int actual = solution.countVowelSubstrings(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "unicornarihan"
        // Output: 0
        String word = "unicornarihan";
        int expected = 0;

        int actual = solution.countVowelSubstrings(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "cuaieuouac"
        // Output: 7
        String word = "cuaieuouac";
        int expected = 7;

        int actual = solution.countVowelSubstrings(word);

        assertEquals(expected, actual);
    }
}
