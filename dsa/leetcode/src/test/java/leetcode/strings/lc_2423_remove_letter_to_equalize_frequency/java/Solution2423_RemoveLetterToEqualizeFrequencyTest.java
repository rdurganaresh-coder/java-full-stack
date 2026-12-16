package leetcode.strings.lc_2423_remove_letter_to_equalize_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2423_RemoveLetterToEqualizeFrequency}.
 * Problem: Remove Letter To Equalize Frequency - https://leetcode.com/problems/remove-letter-to-equalize-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2423_RemoveLetterToEqualizeFrequencyTest {

    private final Solution2423_RemoveLetterToEqualizeFrequency solution = new Solution2423_RemoveLetterToEqualizeFrequency();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abcc"
        // Output: true
        String word = "abcc";
        boolean expected = true;

        boolean actual = solution.equalFrequency(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aazz"
        // Output: false
        String word = "aazz";
        boolean expected = false;

        boolean actual = solution.equalFrequency(word);

        assertEquals(expected, actual);
    }
}
