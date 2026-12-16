package leetcode.strings.lc_0859_buddy_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0859_BuddyStrings}.
 * Problem: Buddy Strings - https://leetcode.com/problems/buddy-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0859_BuddyStringsTest {

    private final Solution0859_BuddyStrings solution = new Solution0859_BuddyStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ab", goal = "ba"
        // Output: true
        String s = "ab";
        String goal = "ba";
        boolean expected = true;

        boolean actual = solution.buddyStrings(s, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ab", goal = "ab"
        // Output: false
        String s = "ab";
        String goal = "ab";
        boolean expected = false;

        boolean actual = solution.buddyStrings(s, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aa", goal = "aa"
        // Output: true
        String s = "aa";
        String goal = "aa";
        boolean expected = true;

        boolean actual = solution.buddyStrings(s, goal);

        assertEquals(expected, actual);
    }
}
