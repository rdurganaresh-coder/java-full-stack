package leetcode.strings.lc_0953_verifying_an_alien_dictionary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0953_VerifyingAnAlienDictionary_Approach1}.
 * Problem: Verifying an Alien Dictionary - https://leetcode.com/problems/verifying-an-alien-dictionary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0953_VerifyingAnAlienDictionary_Approach1Test {

    private final Solution0953_VerifyingAnAlienDictionary_Approach1 solution = new Solution0953_VerifyingAnAlienDictionary_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["hello","leetcode"], order = "hlabcdefgijkmnopqrstuvwxyz"
        // Output: true
        String[] words = new String[]{"hello", "leetcode"};
        String order = "hlabcdefgijkmnopqrstuvwxyz";
        boolean expected = true;

        boolean actual = solution.isAlienSorted(words, order);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["word","world","row"], order = "worldabcefghijkmnpqstuvxyz"
        // Output: false
        String[] words = new String[]{"word", "world", "row"};
        String order = "worldabcefghijkmnpqstuvxyz";
        boolean expected = false;

        boolean actual = solution.isAlienSorted(words, order);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["apple","app"], order = "abcdefghijklmnopqrstuvwxyz"
        // Output: false
        String[] words = new String[]{"apple", "app"};
        String order = "abcdefghijklmnopqrstuvwxyz";
        boolean expected = false;

        boolean actual = solution.isAlienSorted(words, order);

        assertEquals(expected, actual);
    }
}
