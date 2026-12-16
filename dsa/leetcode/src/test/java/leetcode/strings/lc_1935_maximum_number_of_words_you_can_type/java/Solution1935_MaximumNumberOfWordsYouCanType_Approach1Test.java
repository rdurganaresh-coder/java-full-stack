package leetcode.strings.lc_1935_maximum_number_of_words_you_can_type.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1935_MaximumNumberOfWordsYouCanType_Approach1}.
 * Problem: Maximum Number of Words You Can Type - https://leetcode.com/problems/maximum-number-of-words-you-can-type/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1935_MaximumNumberOfWordsYouCanType_Approach1Test {

    private final Solution1935_MaximumNumberOfWordsYouCanType_Approach1 solution = new Solution1935_MaximumNumberOfWordsYouCanType_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "hello world", brokenLetters = "ad"
        // Output: 1
        String text = "hello world";
        String brokenLetters = "ad";
        int expected = 1;

        int actual = solution.canBeTypedWords(text, brokenLetters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "leet code", brokenLetters = "lt"
        // Output: 1
        String text = "leet code";
        String brokenLetters = "lt";
        int expected = 1;

        int actual = solution.canBeTypedWords(text, brokenLetters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text = "leet code", brokenLetters = "e"
        // Output: 0
        String text = "leet code";
        String brokenLetters = "e";
        int expected = 0;

        int actual = solution.canBeTypedWords(text, brokenLetters);

        assertEquals(expected, actual);
    }
}
