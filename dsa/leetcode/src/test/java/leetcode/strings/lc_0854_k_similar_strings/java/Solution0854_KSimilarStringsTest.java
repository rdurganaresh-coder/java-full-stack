package leetcode.strings.lc_0854_k_similar_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0854_KSimilarStrings}.
 * Problem: K-Similar Strings - https://leetcode.com/problems/k-similar-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0854_KSimilarStringsTest {

    private final Solution0854_KSimilarStrings solution = new Solution0854_KSimilarStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "ab", s2 = "ba"
        // Output: 1
        String s1 = "ab";
        String s2 = "ba";
        int expected = 1;

        int actual = solution.kSimilarity(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "abc", s2 = "bca"
        // Output: 2
        String s1 = "abc";
        String s2 = "bca";
        int expected = 2;

        int actual = solution.kSimilarity(s1, s2);

        assertEquals(expected, actual);
    }
}
