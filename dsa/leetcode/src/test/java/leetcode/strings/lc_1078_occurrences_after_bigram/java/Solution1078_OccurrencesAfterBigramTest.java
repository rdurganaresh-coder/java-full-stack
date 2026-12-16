package leetcode.strings.lc_1078_occurrences_after_bigram.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1078_OccurrencesAfterBigram}.
 * Problem: Occurrences After Bigram - https://leetcode.com/problems/occurrences-after-bigram/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1078_OccurrencesAfterBigramTest {

    private final Solution1078_OccurrencesAfterBigram solution = new Solution1078_OccurrencesAfterBigram();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "alice is a good girl she is a good student", first = "a", second = "good"
        // Output: ["girl","student"]
        String text = "alice is a good girl she is a good student";
        String first = "a";
        String second = "good";
        String[] expected = new String[]{"girl", "student"};

        String[] actual = solution.findOcurrences(text, first, second);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "we will we will rock you", first = "we", second = "will"
        // Output: ["we","rock"]
        String text = "we will we will rock you";
        String first = "we";
        String second = "will";
        String[] expected = new String[]{"we", "rock"};

        String[] actual = solution.findOcurrences(text, first, second);

        assertArrayEquals(expected, actual);
    }
}
