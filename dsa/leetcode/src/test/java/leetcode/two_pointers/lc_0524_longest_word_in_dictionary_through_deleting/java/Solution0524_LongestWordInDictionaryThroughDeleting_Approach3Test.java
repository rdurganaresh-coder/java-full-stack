package leetcode.two_pointers.lc_0524_longest_word_in_dictionary_through_deleting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0524_LongestWordInDictionaryThroughDeleting_Approach3}.
 * Problem: Longest Word in Dictionary through Deleting - https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0524_LongestWordInDictionaryThroughDeleting_Approach3Test {

    private final Solution0524_LongestWordInDictionaryThroughDeleting_Approach3 solution = new Solution0524_LongestWordInDictionaryThroughDeleting_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abpcplea", dictionary = ["ale","apple","monkey","plea"]
        // Output: "apple"
        String s = "abpcplea";
        List<String> d = new ArrayList<>(List.of("ale", "apple", "monkey", "plea"));
        String expected = "apple";

        String actual = solution.findLongestWord(s, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abpcplea", dictionary = ["a","b","c"]
        // Output: "a"
        String s = "abpcplea";
        List<String> d = new ArrayList<>(List.of("a", "b", "c"));
        String expected = "a";

        String actual = solution.findLongestWord(s, d);

        assertEquals(expected, actual);
    }
}
