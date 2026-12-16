package leetcode.math_bits.lc_0273_integer_to_english_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0273_IntegerToEnglishWords_Approach3}.
 * Problem: Integer to English Words - https://leetcode.com/problems/integer-to-english-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0273_IntegerToEnglishWords_Approach3Test {

    private final Solution0273_IntegerToEnglishWords_Approach3 solution = new Solution0273_IntegerToEnglishWords_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 123
        // Output: "One Hundred Twenty Three"
        int num = 123;
        String expected = "One Hundred Twenty Three";

        String actual = solution.numberToWords(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 12345
        // Output: "Twelve Thousand Three Hundred Forty Five"
        int num = 12345;
        String expected = "Twelve Thousand Three Hundred Forty Five";

        String actual = solution.numberToWords(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 1234567
        // Output: "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"
        int num = 1234567;
        String expected = "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven";

        String actual = solution.numberToWords(num);

        assertEquals(expected, actual);
    }
}
