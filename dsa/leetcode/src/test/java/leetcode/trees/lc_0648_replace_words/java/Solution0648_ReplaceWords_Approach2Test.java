package leetcode.trees.lc_0648_replace_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0648_ReplaceWords_Approach2}.
 * Problem: Replace Words - https://leetcode.com/problems/replace-words/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0648_ReplaceWords_Approach2Test {

    private final Solution0648_ReplaceWords_Approach2 solution = new Solution0648_ReplaceWords_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
        // Output: "the cat was rat by the bat"
        List<String> dictionary = new ArrayList<>(List.of("cat", "bat", "rat"));
        String sentence = "the cattle was rattled by the battery";
        String expected = "the cat was rat by the bat";

        String actual = solution.replaceWords(dictionary, sentence);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
        // Output: "a a b c"
        List<String> dictionary = new ArrayList<>(List.of("a", "b", "c"));
        String sentence = "aadsfasf absbs bbab cadsfafs";
        String expected = "a a b c";

        String actual = solution.replaceWords(dictionary, sentence);

        assertEquals(expected, actual);
    }
}
