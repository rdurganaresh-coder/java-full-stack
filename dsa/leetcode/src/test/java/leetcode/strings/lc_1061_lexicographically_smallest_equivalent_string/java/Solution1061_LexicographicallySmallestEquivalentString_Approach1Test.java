package leetcode.strings.lc_1061_lexicographically_smallest_equivalent_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1061_LexicographicallySmallestEquivalentString_Approach1}.
 * Problem: Lexicographically Smallest Equivalent String - https://leetcode.com/problems/lexicographically-smallest-equivalent-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1061_LexicographicallySmallestEquivalentString_Approach1Test {

    private final Solution1061_LexicographicallySmallestEquivalentString_Approach1 solution = new Solution1061_LexicographicallySmallestEquivalentString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "parker", s2 = "morris", baseStr = "parser"
        // Output: "makkek"
        String s1 = "parker";
        String s2 = "morris";
        String baseStr = "parser";
        String expected = "makkek";

        String actual = solution.smallestEquivalentString(s1, s2, baseStr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "hello", s2 = "world", baseStr = "hold"
        // Output: "hdld"
        String s1 = "hello";
        String s2 = "world";
        String baseStr = "hold";
        String expected = "hdld";

        String actual = solution.smallestEquivalentString(s1, s2, baseStr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "leetcode", s2 = "programs", baseStr = "sourcecode"
        // Output: "aauaaaaada"
        String s1 = "leetcode";
        String s2 = "programs";
        String baseStr = "sourcecode";
        String expected = "aauaaaaada";

        String actual = solution.smallestEquivalentString(s1, s2, baseStr);

        assertEquals(expected, actual);
    }
}
