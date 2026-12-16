package leetcode.stacks_queues.lc_2000_reverse_prefix_of_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2000_ReversePrefixOfWord_Approach3}.
 * Problem: Reverse Prefix of Word - https://leetcode.com/problems/reverse-prefix-of-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2000_ReversePrefixOfWord_Approach3Test {

    private final Solution2000_ReversePrefixOfWord_Approach3 solution = new Solution2000_ReversePrefixOfWord_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abcdefd", ch = "d"
        // Output: "dcbaefd"
        String word = "abcdefd";
        char ch = 'd';
        String expected = "dcbaefd";

        String actual = solution.reversePrefix(word, ch);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "xyxzxe", ch = "z"
        // Output: "zxyxxe"
        String word = "xyxzxe";
        char ch = 'z';
        String expected = "zxyxxe";

        String actual = solution.reversePrefix(word, ch);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "abcd", ch = "z"
        // Output: "abcd"
        String word = "abcd";
        char ch = 'z';
        String expected = "abcd";

        String actual = solution.reversePrefix(word, ch);

        assertEquals(expected, actual);
    }
}
