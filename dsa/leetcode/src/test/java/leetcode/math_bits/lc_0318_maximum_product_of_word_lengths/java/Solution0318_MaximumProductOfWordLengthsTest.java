package leetcode.math_bits.lc_0318_maximum_product_of_word_lengths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0318_MaximumProductOfWordLengths}.
 * Problem: Maximum Product of Word Lengths - https://leetcode.com/problems/maximum-product-of-word-lengths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0318_MaximumProductOfWordLengthsTest {

    private final Solution0318_MaximumProductOfWordLengths solution = new Solution0318_MaximumProductOfWordLengths();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abcw","baz","foo","bar","xtfn","abcdef"]
        // Output: 16
        String[] words = new String[]{"abcw", "baz", "foo", "bar", "xtfn", "abcdef"};
        int expected = 16;

        int actual = solution.maxProduct(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","ab","abc","d","cd","bcd","abcd"]
        // Output: 4
        String[] words = new String[]{"a", "ab", "abc", "d", "cd", "bcd", "abcd"};
        int expected = 4;

        int actual = solution.maxProduct(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["a","aa","aaa","aaaa"]
        // Output: 0
        String[] words = new String[]{"a", "aa", "aaa", "aaaa"};
        int expected = 0;

        int actual = solution.maxProduct(words);

        assertEquals(expected, actual);
    }
}
