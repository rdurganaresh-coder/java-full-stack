package leetcode.strings.lc_0242_valid_anagram.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0242_ValidAnagram_Approach2}.
 * Problem: Valid Anagram - https://leetcode.com/problems/valid-anagram/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0242_ValidAnagram_Approach2Test {

    private final Solution0242_ValidAnagram_Approach2 solution = new Solution0242_ValidAnagram_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "anagram", t = "nagaram"
        // Output: true
        String s = "anagram";
        String t = "nagaram";
        boolean expected = true;

        boolean actual = solution.isAnagram(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "rat", t = "car"
        // Output: false
        String s = "rat";
        String t = "car";
        boolean expected = false;

        boolean actual = solution.isAnagram(s, t);

        assertEquals(expected, actual);
    }
}
