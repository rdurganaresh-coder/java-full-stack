package leetcode.math_bits.lc_2842_count_k_subsequences_of_a_string_with_maximum_beauty.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1}.
 * Problem: Count K-Subsequences of a String With Maximum Beauty - https://leetcode.com/problems/count-k-subsequences-of-a-string-with-maximum-beauty/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1Test {

    private final Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1 solution = new Solution2842_CountKSubsequencesOfAStringWithMaximumBeauty_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bcca", k = 2
        // Output: 4
        String s = "bcca";
        int k = 2;
        int expected = 4;

        int actual = solution.countKSubsequencesWithMaxBeauty(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abbcd", k = 4
        // Output: 2
        String s = "abbcd";
        int k = 4;
        int expected = 2;

        int actual = solution.countKSubsequencesWithMaxBeauty(s, k);

        assertEquals(expected, actual);
    }
}
