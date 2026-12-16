package leetcode.trees.lc_0820_short_encoding_of_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0820_ShortEncodingOfWords_Approach2}.
 * Problem: Short Encoding of Words - https://leetcode.com/problems/short-encoding-of-words/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0820_ShortEncodingOfWords_Approach2Test {

    private final Solution0820_ShortEncodingOfWords_Approach2 solution = new Solution0820_ShortEncodingOfWords_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["time", "me", "bell"]
        // Output: 10
        String[] words = new String[]{"time", "me", "bell"};
        int expected = 10;

        int actual = solution.minimumLengthEncoding(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["t"]
        // Output: 2
        String[] words = new String[]{"t"};
        int expected = 2;

        int actual = solution.minimumLengthEncoding(words);

        assertEquals(expected, actual);
    }
}
