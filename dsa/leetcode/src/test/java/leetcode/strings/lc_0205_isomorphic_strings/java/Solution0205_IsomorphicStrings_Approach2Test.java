package leetcode.strings.lc_0205_isomorphic_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0205_IsomorphicStrings_Approach2}.
 * Problem: Isomorphic Strings - https://leetcode.com/problems/isomorphic-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0205_IsomorphicStrings_Approach2Test {

    private final Solution0205_IsomorphicStrings_Approach2 solution = new Solution0205_IsomorphicStrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "egg", t = "add"
        // Output: true
        String s = "egg";
        String t = "add";
        boolean expected = true;

        boolean actual = solution.isIsomorphic(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "f11", t = "b23"
        // Output: false
        String s = "f11";
        String t = "b23";
        boolean expected = false;

        boolean actual = solution.isIsomorphic(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "paper", t = "title"
        // Output: true
        String s = "paper";
        String t = "title";
        boolean expected = true;

        boolean actual = solution.isIsomorphic(s, t);

        assertEquals(expected, actual);
    }
}
