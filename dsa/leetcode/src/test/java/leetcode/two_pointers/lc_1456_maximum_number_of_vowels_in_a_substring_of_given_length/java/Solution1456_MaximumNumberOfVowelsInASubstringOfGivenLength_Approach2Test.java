package leetcode.two_pointers.lc_1456_maximum_number_of_vowels_in_a_substring_of_given_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2}.
 * Problem: Maximum Number of Vowels in a Substring of Given Length - https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2Test {

    private final Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2 solution = new Solution1456_MaximumNumberOfVowelsInASubstringOfGivenLength_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abciiidef", k = 3
        // Output: 3
        String s = "abciiidef";
        int k = 3;
        int expected = 3;

        int actual = solution.maxVowels(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aeiou", k = 2
        // Output: 2
        String s = "aeiou";
        int k = 2;
        int expected = 2;

        int actual = solution.maxVowels(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "leetcode", k = 3
        // Output: 2
        String s = "leetcode";
        int k = 3;
        int expected = 2;

        int actual = solution.maxVowels(s, k);

        assertEquals(expected, actual);
    }
}
