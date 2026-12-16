package leetcode.dp.lc_1668_maximum_repeating_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1668_MaximumRepeatingSubstring}.
 * Problem: Maximum Repeating Substring - https://leetcode.com/problems/maximum-repeating-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1668_MaximumRepeatingSubstringTest {

    private final Solution1668_MaximumRepeatingSubstring solution = new Solution1668_MaximumRepeatingSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sequence = "ababc", word = "ab"
        // Output: 2
        String sequence = "ababc";
        String word = "ab";
        int expected = 2;

        int actual = solution.maxRepeating(sequence, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sequence = "ababc", word = "ba"
        // Output: 1
        String sequence = "ababc";
        String word = "ba";
        int expected = 1;

        int actual = solution.maxRepeating(sequence, word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  sequence = "ababc", word = "ac"
        // Output: 0
        String sequence = "ababc";
        String word = "ac";
        int expected = 0;

        int actual = solution.maxRepeating(sequence, word);

        assertEquals(expected, actual);
    }
}
