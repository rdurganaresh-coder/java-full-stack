package leetcode.two_pointers.lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi}.
 * Problem: Count Substrings That Can Be Rearranged to Contain a String II - https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIiTest {

    private final Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi solution = new Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "bcca", word2 = "abc"
        // Output: 1
        String word1 = "bcca";
        String word2 = "abc";
        long expected = 1L;

        long actual = solution.validSubstringCount(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "abcabc", word2 = "abc"
        // Output: 10
        String word1 = "abcabc";
        String word2 = "abc";
        long expected = 10L;

        long actual = solution.validSubstringCount(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "abcabc", word2 = "aaabc"
        // Output: 0
        String word1 = "abcabc";
        String word2 = "aaabc";
        long expected = 0L;

        long actual = solution.validSubstringCount(word1, word2);

        assertEquals(expected, actual);
    }
}
