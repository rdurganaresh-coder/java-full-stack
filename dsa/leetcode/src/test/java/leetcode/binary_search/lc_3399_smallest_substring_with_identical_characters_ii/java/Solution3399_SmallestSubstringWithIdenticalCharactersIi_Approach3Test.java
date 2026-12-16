package leetcode.binary_search.lc_3399_smallest_substring_with_identical_characters_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3}.
 * Problem: Smallest Substring With Identical Characters II - https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3Test {

    private final Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3 solution = new Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "000001", numOps = 1
        // Output: 2
        String s = "000001";
        int numOps = 1;
        int expected = 2;

        int actual = solution.minLength(s, numOps);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0000", numOps = 2
        // Output: 1
        String s = "0000";
        int numOps = 2;
        int expected = 1;

        int actual = solution.minLength(s, numOps);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0101", numOps = 0
        // Output: 1
        String s = "0101";
        int numOps = 0;
        int expected = 1;

        int actual = solution.minLength(s, numOps);

        assertEquals(expected, actual);
    }
}
