package leetcode.strings.lc_1400_construct_k_palindrome_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1400_ConstructKPalindromeStrings_Approach2}.
 * Problem: Construct K Palindrome Strings - https://leetcode.com/problems/construct-k-palindrome-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1400_ConstructKPalindromeStrings_Approach2Test {

    private final Solution1400_ConstructKPalindromeStrings_Approach2 solution = new Solution1400_ConstructKPalindromeStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "annabelle", k = 2
        // Output: true
        String s = "annabelle";
        int k = 2;
        boolean expected = true;

        boolean actual = solution.canConstruct(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode", k = 3
        // Output: false
        String s = "leetcode";
        int k = 3;
        boolean expected = false;

        boolean actual = solution.canConstruct(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "true", k = 4
        // Output: true
        String s = "true";
        int k = 4;
        boolean expected = true;

        boolean actual = solution.canConstruct(s, k);

        assertEquals(expected, actual);
    }
}
