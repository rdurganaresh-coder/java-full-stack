package leetcode.math_bits.lc_0423_reconstruct_original_digits_from_english.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0423_ReconstructOriginalDigitsFromEnglish}.
 * Problem: Reconstruct Original Digits from English - https://leetcode.com/problems/reconstruct-original-digits-from-english/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0423_ReconstructOriginalDigitsFromEnglishTest {

    private final Solution0423_ReconstructOriginalDigitsFromEnglish solution = new Solution0423_ReconstructOriginalDigitsFromEnglish();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "owoztneoer"
        // Output: "012"
        String s = "owoztneoer";
        String expected = "012";

        String actual = solution.originalDigits(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "fviefuro"
        // Output: "45"
        String s = "fviefuro";
        String expected = "45";

        String actual = solution.originalDigits(s);

        assertEquals(expected, actual);
    }
}
