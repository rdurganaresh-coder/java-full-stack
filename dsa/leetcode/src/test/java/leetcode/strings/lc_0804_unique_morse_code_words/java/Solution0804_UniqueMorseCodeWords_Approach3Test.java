package leetcode.strings.lc_0804_unique_morse_code_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0804_UniqueMorseCodeWords_Approach3}.
 * Problem: Unique Morse Code Words - https://leetcode.com/problems/unique-morse-code-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0804_UniqueMorseCodeWords_Approach3Test {

    private final Solution0804_UniqueMorseCodeWords_Approach3 solution = new Solution0804_UniqueMorseCodeWords_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["gin","zen","gig","msg"]
        // Output: 2
        String[] words = new String[]{"gin", "zen", "gig", "msg"};
        int expected = 2;

        int actual = solution.uniqueMorseRepresentations(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a"]
        // Output: 1
        String[] words = new String[]{"a"};
        int expected = 1;

        int actual = solution.uniqueMorseRepresentations(words);

        assertEquals(expected, actual);
    }
}
