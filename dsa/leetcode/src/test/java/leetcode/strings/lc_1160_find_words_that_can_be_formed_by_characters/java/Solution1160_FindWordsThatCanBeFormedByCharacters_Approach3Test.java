package leetcode.strings.lc_1160_find_words_that_can_be_formed_by_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3}.
 * Problem: Find Words That Can Be Formed by Characters - https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3Test {

    private final Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3 solution = new Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["cat","bt","hat","tree"], chars = "atach"
        // Output: 6
        String[] words = new String[]{"cat", "bt", "hat", "tree"};
        String chars = "atach";
        int expected = 6;

        int actual = solution.countCharacters(words, chars);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["hello","world","leetcode"], chars = "welldonehoneyr"
        // Output: 10
        String[] words = new String[]{"hello", "world", "leetcode"};
        String chars = "welldonehoneyr";
        int expected = 10;

        int actual = solution.countCharacters(words, chars);

        assertEquals(expected, actual);
    }
}
