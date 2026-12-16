package leetcode.strings.lc_2075_decode_the_slanted_ciphertext.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2075_DecodeTheSlantedCiphertext_Approach2}.
 * Problem: Decode the Slanted Ciphertext - https://leetcode.com/problems/decode-the-slanted-ciphertext/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2075_DecodeTheSlantedCiphertext_Approach2Test {

    private final Solution2075_DecodeTheSlantedCiphertext_Approach2 solution = new Solution2075_DecodeTheSlantedCiphertext_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  encodedText = "ch   ie   pr", rows = 3
        // Output: "cipher"
        String s = "ch   ie   pr";
        int rows = 3;
        String expected = "cipher";

        String actual = solution.decodeCiphertext(s, rows);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  encodedText = "iveo    eed   l te   olc", rows = 4
        // Output: "i love leetcode"
        String s = "iveo    eed   l te   olc";
        int rows = 4;
        String expected = "i love leetcode";

        String actual = solution.decodeCiphertext(s, rows);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  encodedText = "coding", rows = 1
        // Output: "coding"
        String s = "coding";
        int rows = 1;
        String expected = "coding";

        String actual = solution.decodeCiphertext(s, rows);

        assertEquals(expected, actual);
    }
}
