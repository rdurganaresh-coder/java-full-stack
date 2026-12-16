package leetcode.dp.lc_2063_vowels_of_all_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2063_VowelsOfAllSubstrings}.
 * Problem: Vowels of All Substrings - https://leetcode.com/problems/vowels-of-all-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2063_VowelsOfAllSubstringsTest {

    private final Solution2063_VowelsOfAllSubstrings solution = new Solution2063_VowelsOfAllSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aba"
        // Output: 6
        String word = "aba";
        long expected = 6L;

        long actual = solution.countVowels(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "abc"
        // Output: 3
        String word = "abc";
        long expected = 3L;

        long actual = solution.countVowels(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "ltcd"
        // Output: 0
        String word = "ltcd";
        long expected = 0L;

        long actual = solution.countVowels(word);

        assertEquals(expected, actual);
    }
}
