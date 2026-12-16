package leetcode.backtracking.lc_1239_maximum_length_of_a_concatenated_string_with_unique_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters}.
 * Problem: Maximum Length of a Concatenated String with Unique Characters - https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharactersTest {

    private final Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters solution = new Solution1239_MaximumLengthOfAConcatenatedStringWithUniqueCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = ["un","iq","ue"]
        // Output: 4
        List<String> arr = new ArrayList<>(List.of("un", "iq", "ue"));
        int expected = 4;

        int actual = solution.maxLength(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = ["cha","r","act","ers"]
        // Output: 6
        List<String> arr = new ArrayList<>(List.of("cha", "r", "act", "ers"));
        int expected = 6;

        int actual = solution.maxLength(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = ["abcdefghijklmnopqrstuvwxyz"]
        // Output: 26
        List<String> arr = new ArrayList<>(List.of("abcdefghijklmnopqrstuvwxyz"));
        int expected = 26;

        int actual = solution.maxLength(arr);

        assertEquals(expected, actual);
    }
}
