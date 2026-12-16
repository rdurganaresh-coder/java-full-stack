package leetcode.strings.lc_1592_rearrange_spaces_between_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1592_RearrangeSpacesBetweenWords}.
 * Problem: Rearrange Spaces Between Words - https://leetcode.com/problems/rearrange-spaces-between-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1592_RearrangeSpacesBetweenWordsTest {

    private final Solution1592_RearrangeSpacesBetweenWords solution = new Solution1592_RearrangeSpacesBetweenWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "  this   is  a sentence "
        // Output: "this   is   a   sentence"
        String text = "  this   is  a sentence ";
        String expected = "this   is   a   sentence";

        String actual = solution.reorderSpaces(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = " practice   makes   perfect"
        // Output: "practice   makes   perfect "
        String text = " practice   makes   perfect";
        String expected = "practice   makes   perfect ";

        String actual = solution.reorderSpaces(text);

        assertEquals(expected, actual);
    }
}
