package leetcode.stacks_queues.lc_2030_smallest_k_length_subsequence_with_occurrences_of_a_letter.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter}.
 * Problem: Smallest K-Length Subsequence With Occurrences of a Letter - https://leetcode.com/problems/smallest-k-length-subsequence-with-occurrences-of-a-letter/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetterTest {

    private final Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter solution = new Solution2030_SmallestKLengthSubsequenceWithOccurrencesOfALetter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leet", k = 3, letter = "e", repetition = 1
        // Output: "eet"
        String s = "leet";
        int k = 3;
        char letter = 'e';
        int repetition = 1;
        String expected = "eet";

        String actual = solution.smallestSubsequence(s, k, letter, repetition);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode", k = 4, letter = "e", repetition = 2
        // Output: "ecde"
        String s = "leetcode";
        int k = 4;
        char letter = 'e';
        int repetition = 2;
        String expected = "ecde";

        String actual = solution.smallestSubsequence(s, k, letter, repetition);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bb", k = 2, letter = "b", repetition = 2
        // Output: "bb"
        String s = "bb";
        int k = 2;
        char letter = 'b';
        int repetition = 2;
        String expected = "bb";

        String actual = solution.smallestSubsequence(s, k, letter, repetition);

        assertEquals(expected, actual);
    }
}
