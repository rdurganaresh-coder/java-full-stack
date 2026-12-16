package leetcode.trees.lc_0472_concatenated_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0472_ConcatenatedWords_Approach2}.
 * Problem: Concatenated Words - https://leetcode.com/problems/concatenated-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0472_ConcatenatedWords_Approach2Test {

    private final Solution0472_ConcatenatedWords_Approach2 solution = new Solution0472_ConcatenatedWords_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]
        // Output: ["catsdogcats","dogcatsdog","ratcatdogcat"]
        String[] words = new String[]{"cat", "cats", "catsdogcats", "dog", "dogcatsdog", "hippopotamuses", "rat", "ratcatdogcat"};
        List<String> expected = List.of("catsdogcats", "dogcatsdog", "ratcatdogcat");

        List<String> actual = solution.findAllConcatenatedWordsInADict(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["cat","dog","catdog"]
        // Output: ["catdog"]
        String[] words = new String[]{"cat", "dog", "catdog"};
        List<String> expected = List.of("catdog");

        List<String> actual = solution.findAllConcatenatedWordsInADict(words);

        assertEquals(expected, actual);
    }
}
