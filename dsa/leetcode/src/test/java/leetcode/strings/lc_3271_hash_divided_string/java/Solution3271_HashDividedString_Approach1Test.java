package leetcode.strings.lc_3271_hash_divided_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3271_HashDividedString_Approach1}.
 * Problem: Hash Divided String - https://leetcode.com/problems/hash-divided-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3271_HashDividedString_Approach1Test {

    private final Solution3271_HashDividedString_Approach1 solution = new Solution3271_HashDividedString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", k = 2
        // Output: "bf"
        String s = "abcd";
        int k = 2;
        String expected = "bf";

        String actual = solution.stringHash(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "mxz", k = 3
        // Output: "i"
        String s = "mxz";
        int k = 3;
        String expected = "i";

        String actual = solution.stringHash(s, k);

        assertEquals(expected, actual);
    }
}
