package leetcode.trees.lc_0336_palindrome_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0336_PalindromePairs}.
 * Problem: Palindrome Pairs - https://leetcode.com/problems/palindrome-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0336_PalindromePairsTest {

    private final Solution0336_PalindromePairs solution = new Solution0336_PalindromePairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abcd","dcba","lls","s","sssll"]
        // Output: [[0,1],[1,0],[3,2],[2,4]]
        String[] words = new String[]{"abcd", "dcba", "lls", "s", "sssll"};
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(1, 0), List.of(3, 2), List.of(2, 4));

        List<List<Integer>> actual = solution.palindromePairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["bat","tab","cat"]
        // Output: [[0,1],[1,0]]
        String[] words = new String[]{"bat", "tab", "cat"};
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(1, 0));

        List<List<Integer>> actual = solution.palindromePairs(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["a",""]
        // Output: [[0,1],[1,0]]
        String[] words = new String[]{"a", ""};
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(1, 0));

        List<List<Integer>> actual = solution.palindromePairs(words);

        assertEquals(expected, actual);
    }
}
