package leetcode.strings.lc_3365_rearrange_k_substrings_to_form_target_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3365_RearrangeKSubstringsToFormTargetString_Approach2}.
 * Problem: Rearrange K Substrings to Form Target String - https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3365_RearrangeKSubstringsToFormTargetString_Approach2Test {

    private final Solution3365_RearrangeKSubstringsToFormTargetString_Approach2 solution = new Solution3365_RearrangeKSubstringsToFormTargetString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", t = "cdab", k = 2
        // Output: true
        String s = "abcd";
        String t = "cdab";
        int k = 2;
        boolean expected = true;

        boolean actual = solution.isPossibleToRearrange(s, t, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabbcc", t = "bbaacc", k = 3
        // Output: true
        String s = "aabbcc";
        String t = "bbaacc";
        int k = 3;
        boolean expected = true;

        boolean actual = solution.isPossibleToRearrange(s, t, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aabbcc", t = "bbaacc", k = 2
        // Output: false
        String s = "aabbcc";
        String t = "bbaacc";
        int k = 2;
        boolean expected = false;

        boolean actual = solution.isPossibleToRearrange(s, t, k);

        assertEquals(expected, actual);
    }
}
