package leetcode.two_pointers.lc_0809_expressive_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0809_ExpressiveWords}.
 * Problem: Expressive Words - https://leetcode.com/problems/expressive-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0809_ExpressiveWordsTest {

    private final Solution0809_ExpressiveWords solution = new Solution0809_ExpressiveWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "heeellooo", words = ["hello", "hi", "helo"]
        // Output: 1
        String s = "heeellooo";
        String[] words = new String[]{"hello", "hi", "helo"};
        int expected = 1;

        int actual = solution.expressiveWords(s, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "zzzzzyyyyy", words = ["zzyy","zy","zyy"]
        // Output: 3
        String s = "zzzzzyyyyy";
        String[] words = new String[]{"zzyy", "zy", "zyy"};
        int expected = 3;

        int actual = solution.expressiveWords(s, words);

        assertEquals(expected, actual);
    }
}
