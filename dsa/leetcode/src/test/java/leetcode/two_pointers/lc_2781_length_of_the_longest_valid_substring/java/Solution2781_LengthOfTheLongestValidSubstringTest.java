package leetcode.two_pointers.lc_2781_length_of_the_longest_valid_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2781_LengthOfTheLongestValidSubstring}.
 * Problem: Length of the Longest Valid Substring - https://leetcode.com/problems/length-of-the-longest-valid-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2781_LengthOfTheLongestValidSubstringTest {

    private final Solution2781_LengthOfTheLongestValidSubstring solution = new Solution2781_LengthOfTheLongestValidSubstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "cbaaaabc", forbidden = ["aaa","cb"]
        // Output: 4
        String word = "cbaaaabc";
        List<String> forbidden = new ArrayList<>(List.of("aaa", "cb"));
        int expected = 4;

        int actual = solution.longestValidSubstring(word, forbidden);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "leetcode", forbidden = ["de","le","e"]
        // Output: 4
        String word = "leetcode";
        List<String> forbidden = new ArrayList<>(List.of("de", "le", "e"));
        int expected = 4;

        int actual = solution.longestValidSubstring(word, forbidden);

        assertEquals(expected, actual);
    }
}
