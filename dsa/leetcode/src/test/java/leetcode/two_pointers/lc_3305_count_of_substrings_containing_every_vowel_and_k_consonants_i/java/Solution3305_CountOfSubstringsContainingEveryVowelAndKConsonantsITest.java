package leetcode.two_pointers.lc_3305_count_of_substrings_containing_every_vowel_and_k_consonants_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI}.
 * Problem: Count of Substrings Containing Every Vowel and K Consonants I - https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsITest {

    private final Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI solution = new Solution3305_CountOfSubstringsContainingEveryVowelAndKConsonantsI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aeioqq", k = 1
        // Output: 0
        String word = "aeioqq";
        int k = 1;
        long expected = 0L;

        long actual = solution.countOfSubstrings(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aeiou", k = 0
        // Output: 1
        String word = "aeiou";
        int k = 0;
        long expected = 1L;

        long actual = solution.countOfSubstrings(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "ieaouqqieaouqq", k = 1
        // Output: 3
        String word = "ieaouqqieaouqq";
        int k = 1;
        long expected = 3L;

        long actual = solution.countOfSubstrings(word, k);

        assertEquals(expected, actual);
    }
}
