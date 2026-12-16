package leetcode.two_pointers.lc_3325_count_substrings_with_k_frequency_characters_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3325_CountSubstringsWithKFrequencyCharactersI}.
 * Problem: Count Substrings With K-Frequency Characters I - https://leetcode.com/problems/count-substrings-with-k-frequency-characters-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3325_CountSubstringsWithKFrequencyCharactersITest {

    private final Solution3325_CountSubstringsWithKFrequencyCharactersI solution = new Solution3325_CountSubstringsWithKFrequencyCharactersI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abacb", k = 2
        // Output: 4
        String s = "abacb";
        int k = 2;
        int expected = 4;

        int actual = solution.numberOfSubstrings(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcde", k = 1
        // Output: 15
        String s = "abcde";
        int k = 1;
        int expected = 15;

        int actual = solution.numberOfSubstrings(s, k);

        assertEquals(expected, actual);
    }
}
