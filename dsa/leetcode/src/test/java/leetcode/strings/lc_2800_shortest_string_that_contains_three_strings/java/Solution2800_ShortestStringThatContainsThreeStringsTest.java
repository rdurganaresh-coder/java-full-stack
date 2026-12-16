package leetcode.strings.lc_2800_shortest_string_that_contains_three_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2800_ShortestStringThatContainsThreeStrings}.
 * Problem: Shortest String That Contains Three Strings - https://leetcode.com/problems/shortest-string-that-contains-three-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2800_ShortestStringThatContainsThreeStringsTest {

    private final Solution2800_ShortestStringThatContainsThreeStrings solution = new Solution2800_ShortestStringThatContainsThreeStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "abc", b = "bca", c = "aaa"
        // Output: "aaabca"
        String a = "abc";
        String b = "bca";
        String c = "aaa";
        String expected = "aaabca";

        String actual = solution.minimumString(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "ab", b = "ba", c = "aba"
        // Output: "aba"
        String a = "ab";
        String b = "ba";
        String c = "aba";
        String expected = "aba";

        String actual = solution.minimumString(a, b, c);

        assertEquals(expected, actual);
    }
}
