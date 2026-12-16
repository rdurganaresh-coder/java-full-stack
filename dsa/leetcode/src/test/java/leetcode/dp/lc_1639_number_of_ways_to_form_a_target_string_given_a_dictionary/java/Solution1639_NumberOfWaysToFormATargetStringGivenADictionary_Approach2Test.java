package leetcode.dp.lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2}.
 * Problem: Number of Ways to Form a Target String Given a Dictionary - https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2Test {

    private final Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2 solution = new Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["acca","bbbb","caca"], target = "aba"
        // Output: 6
        String[] words = new String[]{"acca", "bbbb", "caca"};
        String target = "aba";
        int expected = 6;

        int actual = solution.numWays(words, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abba","baab"], target = "bab"
        // Output: 4
        String[] words = new String[]{"abba", "baab"};
        String target = "bab";
        int expected = 4;

        int actual = solution.numWays(words, target);

        assertEquals(expected, actual);
    }
}
