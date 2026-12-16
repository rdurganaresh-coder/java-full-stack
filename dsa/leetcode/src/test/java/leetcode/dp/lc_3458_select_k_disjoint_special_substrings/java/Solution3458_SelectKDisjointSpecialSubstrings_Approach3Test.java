package leetcode.dp.lc_3458_select_k_disjoint_special_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3458_SelectKDisjointSpecialSubstrings_Approach3}.
 * Problem: Select K Disjoint Special Substrings - https://leetcode.com/problems/select-k-disjoint-special-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3458_SelectKDisjointSpecialSubstrings_Approach3Test {

    private final Solution3458_SelectKDisjointSpecialSubstrings_Approach3 solution = new Solution3458_SelectKDisjointSpecialSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcdbaefab", k = 2
        // Output: true
        String s = "abcdbaefab";
        int k = 2;
        boolean expected = true;

        boolean actual = solution.maxSubstringLength(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cdefdc", k = 3
        // Output: false
        String s = "cdefdc";
        int k = 3;
        boolean expected = false;

        boolean actual = solution.maxSubstringLength(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abeabe", k = 0
        // Output: true
        String s = "abeabe";
        int k = 0;
        boolean expected = true;

        boolean actual = solution.maxSubstringLength(s, k);

        assertEquals(expected, actual);
    }
}
