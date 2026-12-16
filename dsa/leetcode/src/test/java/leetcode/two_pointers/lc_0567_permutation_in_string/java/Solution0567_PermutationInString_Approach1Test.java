package leetcode.two_pointers.lc_0567_permutation_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0567_PermutationInString_Approach1}.
 * Problem: Permutation in String - https://leetcode.com/problems/permutation-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0567_PermutationInString_Approach1Test {

    private final Solution0567_PermutationInString_Approach1 solution = new Solution0567_PermutationInString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "ab", s2 = "eidbaooo"
        // Output: true
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean expected = true;

        boolean actual = solution.checkInclusion(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "ab", s2 = "eidboaoo"
        // Output: false
        String s1 = "ab";
        String s2 = "eidboaoo";
        boolean expected = false;

        boolean actual = solution.checkInclusion(s1, s2);

        assertEquals(expected, actual);
    }
}
