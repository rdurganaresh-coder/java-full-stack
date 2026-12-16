package leetcode.strings.lc_2273_find_resultant_array_after_removing_anagrams.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3}.
 * Problem: Find Resultant Array After Removing Anagrams - https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3Test {

    private final Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3 solution = new Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abba","baba","bbaa","cd","cd"]
        // Output: ["abba","cd"]
        String[] words = new String[]{"abba", "baba", "bbaa", "cd", "cd"};
        List<String> expected = List.of("abba", "cd");

        List<String> actual = solution.removeAnagrams(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","b","c","d","e"]
        // Output: ["a","b","c","d","e"]
        String[] words = new String[]{"a", "b", "c", "d", "e"};
        List<String> expected = List.of("a", "b", "c", "d", "e");

        List<String> actual = solution.removeAnagrams(words);

        assertEquals(expected, actual);
    }
}
