package leetcode.strings.lc_2531_make_number_of_distinct_characters_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2531_MakeNumberOfDistinctCharactersEqual}.
 * Problem: Make Number of Distinct Characters Equal - https://leetcode.com/problems/make-number-of-distinct-characters-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2531_MakeNumberOfDistinctCharactersEqualTest {

    private final Solution2531_MakeNumberOfDistinctCharactersEqual solution = new Solution2531_MakeNumberOfDistinctCharactersEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "ac", word2 = "b"
        // Output: false
        String word1 = "ac";
        String word2 = "b";
        boolean expected = false;

        boolean actual = solution.isItPossible(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "abcc", word2 = "aab"
        // Output: true
        String word1 = "abcc";
        String word2 = "aab";
        boolean expected = true;

        boolean actual = solution.isItPossible(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "abcde", word2 = "fghij"
        // Output: true
        String word1 = "abcde";
        String word2 = "fghij";
        boolean expected = true;

        boolean actual = solution.isItPossible(word1, word2);

        assertEquals(expected, actual);
    }
}
