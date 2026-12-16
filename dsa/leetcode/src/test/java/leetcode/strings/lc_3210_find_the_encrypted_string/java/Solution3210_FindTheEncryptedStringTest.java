package leetcode.strings.lc_3210_find_the_encrypted_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3210_FindTheEncryptedString}.
 * Problem: Find the Encrypted String - https://leetcode.com/problems/find-the-encrypted-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3210_FindTheEncryptedStringTest {

    private final Solution3210_FindTheEncryptedString solution = new Solution3210_FindTheEncryptedString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "dart", k = 3
        // Output: "tdar"
        String s = "dart";
        int k = 3;
        String expected = "tdar";

        String actual = solution.getEncryptedString(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaa", k = 1
        // Output: "aaa"
        String s = "aaa";
        int k = 1;
        String expected = "aaa";

        String actual = solution.getEncryptedString(s, k);

        assertEquals(expected, actual);
    }
}
