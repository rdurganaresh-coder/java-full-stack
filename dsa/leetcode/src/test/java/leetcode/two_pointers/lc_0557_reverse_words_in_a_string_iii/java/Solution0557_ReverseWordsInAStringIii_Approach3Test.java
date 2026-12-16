package leetcode.two_pointers.lc_0557_reverse_words_in_a_string_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0557_ReverseWordsInAStringIii_Approach3}.
 * Problem: Reverse Words in a String III - https://leetcode.com/problems/reverse-words-in-a-string-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0557_ReverseWordsInAStringIii_Approach3Test {

    private final Solution0557_ReverseWordsInAStringIii_Approach3 solution = new Solution0557_ReverseWordsInAStringIii_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "Let's take LeetCode contest"
        // Output: "s'teL ekat edoCteeL tsetnoc"
        String s = "Let's take LeetCode contest";
        String expected = "s'teL ekat edoCteeL tsetnoc";

        String actual = solution.reverseWords(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "Mr Ding"
        // Output: "rM gniD"
        String s = "Mr Ding";
        String expected = "rM gniD";

        String actual = solution.reverseWords(s);

        assertEquals(expected, actual);
    }
}
