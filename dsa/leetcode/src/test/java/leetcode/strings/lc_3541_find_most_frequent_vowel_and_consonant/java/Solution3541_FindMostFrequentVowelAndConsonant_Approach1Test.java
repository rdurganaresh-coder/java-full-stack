package leetcode.strings.lc_3541_find_most_frequent_vowel_and_consonant.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3541_FindMostFrequentVowelAndConsonant_Approach1}.
 * Problem: Find Most Frequent Vowel and Consonant - https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3541_FindMostFrequentVowelAndConsonant_Approach1Test {

    private final Solution3541_FindMostFrequentVowelAndConsonant_Approach1 solution = new Solution3541_FindMostFrequentVowelAndConsonant_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "successes"
        // Output: 6
        String s = "successes";
        int expected = 6;

        int actual = solution.maxFreqSum(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aeiaeia"
        // Output: 3
        String s = "aeiaeia";
        int expected = 3;

        int actual = solution.maxFreqSum(s);

        assertEquals(expected, actual);
    }
}
