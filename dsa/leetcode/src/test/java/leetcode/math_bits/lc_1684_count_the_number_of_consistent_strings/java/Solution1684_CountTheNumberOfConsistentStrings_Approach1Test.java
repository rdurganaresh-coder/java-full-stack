package leetcode.math_bits.lc_1684_count_the_number_of_consistent_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1684_CountTheNumberOfConsistentStrings_Approach1}.
 * Problem: Count the Number of Consistent Strings - https://leetcode.com/problems/count-the-number-of-consistent-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1684_CountTheNumberOfConsistentStrings_Approach1Test {

    private final Solution1684_CountTheNumberOfConsistentStrings_Approach1 solution = new Solution1684_CountTheNumberOfConsistentStrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
        // Output: 2
        String allowed = "ab";
        String[] words = new String[]{"ad", "bd", "aaab", "baa", "badab"};
        int expected = 2;

        int actual = solution.countConsistentStrings(allowed, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
        // Output: 7
        String allowed = "abc";
        String[] words = new String[]{"a", "b", "c", "ab", "ac", "bc", "abc"};
        int expected = 7;

        int actual = solution.countConsistentStrings(allowed, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
        // Output: 4
        String allowed = "cad";
        String[] words = new String[]{"cc", "acd", "b", "ba", "bac", "bad", "ac", "d"};
        int expected = 4;

        int actual = solution.countConsistentStrings(allowed, words);

        assertEquals(expected, actual);
    }
}
