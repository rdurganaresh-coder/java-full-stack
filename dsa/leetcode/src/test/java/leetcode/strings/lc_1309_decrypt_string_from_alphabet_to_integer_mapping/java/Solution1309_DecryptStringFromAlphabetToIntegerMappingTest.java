package leetcode.strings.lc_1309_decrypt_string_from_alphabet_to_integer_mapping.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1309_DecryptStringFromAlphabetToIntegerMapping}.
 * Problem: Decrypt String from Alphabet to Integer Mapping - https://leetcode.com/problems/decrypt-string-from-alphabet-to-integer-mapping/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1309_DecryptStringFromAlphabetToIntegerMappingTest {

    private final Solution1309_DecryptStringFromAlphabetToIntegerMapping solution = new Solution1309_DecryptStringFromAlphabetToIntegerMapping();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "10#11#12"
        // Output: "jkab"
        String s = "10#11#12";
        String expected = "jkab";

        String actual = solution.freqAlphabets(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1326#"
        // Output: "acz"
        String s = "1326#";
        String expected = "acz";

        String actual = solution.freqAlphabets(s);

        assertEquals(expected, actual);
    }
}
