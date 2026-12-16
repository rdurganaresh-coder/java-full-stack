package leetcode.stacks_queues.lc_1544_make_the_string_great.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1544_MakeTheStringGreat}.
 * Problem: Make The String Great - https://leetcode.com/problems/make-the-string-great/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1544_MakeTheStringGreatTest {

    private final Solution1544_MakeTheStringGreat solution = new Solution1544_MakeTheStringGreat();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leEeetcode"
        // Output: "leetcode"
        String s = "leEeetcode";
        String expected = "leetcode";

        String actual = solution.makeGood(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abBAcC"
        // Output: ""
        String s = "abBAcC";
        String expected = "";

        String actual = solution.makeGood(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "s"
        // Output: "s"
        String s = "s";
        String expected = "s";

        String actual = solution.makeGood(s);

        assertEquals(expected, actual);
    }
}
