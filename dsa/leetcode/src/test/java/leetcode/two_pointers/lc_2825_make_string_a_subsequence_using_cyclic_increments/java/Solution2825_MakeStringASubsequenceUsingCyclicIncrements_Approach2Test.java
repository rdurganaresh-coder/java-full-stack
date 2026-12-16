package leetcode.two_pointers.lc_2825_make_string_a_subsequence_using_cyclic_increments.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2}.
 * Problem: Make String a Subsequence Using Cyclic Increments - https://leetcode.com/problems/make-string-a-subsequence-using-cyclic-increments/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2Test {

    private final Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2 solution = new Solution2825_MakeStringASubsequenceUsingCyclicIncrements_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  str1 = "abc", str2 = "ad"
        // Output: true
        String str1 = "abc";
        String str2 = "ad";
        boolean expected = true;

        boolean actual = solution.canMakeSubsequence(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  str1 = "zc", str2 = "ad"
        // Output: true
        String str1 = "zc";
        String str2 = "ad";
        boolean expected = true;

        boolean actual = solution.canMakeSubsequence(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  str1 = "ab", str2 = "d"
        // Output: false
        String str1 = "ab";
        String str2 = "d";
        boolean expected = false;

        boolean actual = solution.canMakeSubsequence(str1, str2);

        assertEquals(expected, actual);
    }
}
