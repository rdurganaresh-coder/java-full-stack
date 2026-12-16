package leetcode.strings.lc_3456_find_special_substring_of_length_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3456_FindSpecialSubstringOfLengthK_Approach2}.
 * Problem: Find Special Substring of Length K - https://leetcode.com/problems/find-special-substring-of-length-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3456_FindSpecialSubstringOfLengthK_Approach2Test {

    private final Solution3456_FindSpecialSubstringOfLengthK_Approach2 solution = new Solution3456_FindSpecialSubstringOfLengthK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabaaa", k = 3
        // Output: true
        String s = "aaabaaa";
        int k = 3;
        boolean expected = true;

        boolean actual = solution.hasSpecialSubstring(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc", k = 2
        // Output: false
        String s = "abc";
        int k = 2;
        boolean expected = false;

        boolean actual = solution.hasSpecialSubstring(s, k);

        assertEquals(expected, actual);
    }
}
