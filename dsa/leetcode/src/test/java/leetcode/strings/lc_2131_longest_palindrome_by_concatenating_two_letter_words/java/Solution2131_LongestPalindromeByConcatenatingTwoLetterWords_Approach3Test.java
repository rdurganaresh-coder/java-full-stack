package leetcode.strings.lc_2131_longest_palindrome_by_concatenating_two_letter_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3}.
 * Problem: Longest Palindrome by Concatenating Two Letter Words - https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3Test {

    private final Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3 solution = new Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["lc","cl","gg"]
        // Output: 6
        String[] words = new String[]{"lc", "cl", "gg"};
        int expected = 6;

        int actual = solution.longestPalindrome(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["ab","ty","yt","lc","cl","ab"]
        // Output: 8
        String[] words = new String[]{"ab", "ty", "yt", "lc", "cl", "ab"};
        int expected = 8;

        int actual = solution.longestPalindrome(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["cc","ll","xx"]
        // Output: 2
        String[] words = new String[]{"cc", "ll", "xx"};
        int expected = 2;

        int actual = solution.longestPalindrome(words);

        assertEquals(expected, actual);
    }
}
