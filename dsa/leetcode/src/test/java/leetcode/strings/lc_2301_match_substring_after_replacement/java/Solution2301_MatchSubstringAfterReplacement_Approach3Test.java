package leetcode.strings.lc_2301_match_substring_after_replacement.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2301_MatchSubstringAfterReplacement_Approach3}.
 * Problem: Match Substring After Replacement - https://leetcode.com/problems/match-substring-after-replacement/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2301_MatchSubstringAfterReplacement_Approach3Test {

    private final Solution2301_MatchSubstringAfterReplacement_Approach3 solution = new Solution2301_MatchSubstringAfterReplacement_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
        // Output: true
        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}};
        boolean expected = true;

        boolean actual = solution.matchReplacement(s, sub, mappings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
        // Output: false
        String s = "fooleetbar";
        String sub = "f00l";
        char[][] mappings = new char[][]{{'o', '0'}};
        boolean expected = false;

        boolean actual = solution.matchReplacement(s, sub, mappings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
        // Output: true
        String s = "Fool33tbaR";
        String sub = "leetd";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}, {'d', 'b'}, {'p', 'b'}};
        boolean expected = true;

        boolean actual = solution.matchReplacement(s, sub, mappings);

        assertEquals(expected, actual);
    }
}
