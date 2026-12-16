package leetcode.strings.lc_2586_count_the_number_of_vowel_strings_in_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2586_CountTheNumberOfVowelStringsInRange}.
 * Problem: Count the Number of Vowel Strings in Range - https://leetcode.com/problems/count-the-number-of-vowel-strings-in-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2586_CountTheNumberOfVowelStringsInRangeTest {

    private final Solution2586_CountTheNumberOfVowelStringsInRange solution = new Solution2586_CountTheNumberOfVowelStringsInRange();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["are","amy","u"], left = 0, right = 2
        // Output: 2
        String[] words = new String[]{"are", "amy", "u"};
        int left = 0;
        int right = 2;
        int expected = 2;

        int actual = solution.vowelStrings(words, left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["hey","aeo","mu","ooo","artro"], left = 1, right = 4
        // Output: 3
        String[] words = new String[]{"hey", "aeo", "mu", "ooo", "artro"};
        int left = 1;
        int right = 4;
        int expected = 3;

        int actual = solution.vowelStrings(words, left, right);

        assertEquals(expected, actual);
    }
}
