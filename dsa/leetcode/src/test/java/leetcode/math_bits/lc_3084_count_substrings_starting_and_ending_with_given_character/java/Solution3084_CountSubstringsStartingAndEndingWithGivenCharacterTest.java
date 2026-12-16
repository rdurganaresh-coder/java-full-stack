package leetcode.math_bits.lc_3084_count_substrings_starting_and_ending_with_given_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter}.
 * Problem: Count Substrings Starting and Ending with Given Character - https://leetcode.com/problems/count-substrings-starting-and-ending-with-given-character/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3084_CountSubstringsStartingAndEndingWithGivenCharacterTest {

    private final Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter solution = new Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abada", c = "a"
        // Output: 6
        String s = "abada";
        char c = 'a';
        long expected = 6L;

        long actual = solution.countSubstrings(s, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "zzz", c = "z"
        // Output: 6
        String s = "zzz";
        char c = 'z';
        long expected = 6L;

        long actual = solution.countSubstrings(s, c);

        assertEquals(expected, actual);
    }
}
