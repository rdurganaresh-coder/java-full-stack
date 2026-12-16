package leetcode.trees.lc_0139_word_break.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0139_WordBreak_Approach1}.
 * Problem: Word Break - https://leetcode.com/problems/word-break/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0139_WordBreak_Approach1Test {

    private final Solution0139_WordBreak_Approach1 solution = new Solution0139_WordBreak_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode", wordDict = ["leet","code"]
        // Output: true
        String s = "leetcode";
        List<String> wordDict = new ArrayList<>(List.of("leet", "code"));
        boolean expected = true;

        boolean actual = solution.wordBreak(s, wordDict);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "applepenapple", wordDict = ["apple","pen"]
        // Output: true
        String s = "applepenapple";
        List<String> wordDict = new ArrayList<>(List.of("apple", "pen"));
        boolean expected = true;

        boolean actual = solution.wordBreak(s, wordDict);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
        // Output: false
        String s = "catsandog";
        List<String> wordDict = new ArrayList<>(List.of("cats", "dog", "sand", "and", "cat"));
        boolean expected = false;

        boolean actual = solution.wordBreak(s, wordDict);

        assertEquals(expected, actual);
    }
}
