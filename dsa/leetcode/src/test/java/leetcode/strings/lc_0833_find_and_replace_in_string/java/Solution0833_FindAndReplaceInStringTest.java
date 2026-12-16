package leetcode.strings.lc_0833_find_and_replace_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0833_FindAndReplaceInString}.
 * Problem: Find And Replace in String - https://leetcode.com/problems/find-and-replace-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0833_FindAndReplaceInStringTest {

    private final Solution0833_FindAndReplaceInString solution = new Solution0833_FindAndReplaceInString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", indices = [0, 2], sources = ["a", "cd"], targets = ["eee", "ffff"]
        // Output: "eeebffff"
        String s = "abcd";
        int[] indices = new int[]{0, 2};
        String[] sources = new String[]{"a", "cd"};
        String[] targets = new String[]{"eee", "ffff"};
        String expected = "eeebffff";

        String actual = solution.findReplaceString(s, indices, sources, targets);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd", indices = [0, 2], sources = ["ab","ec"], targets = ["eee","ffff"]
        // Output: "eeecd"
        String s = "abcd";
        int[] indices = new int[]{0, 2};
        String[] sources = new String[]{"ab", "ec"};
        String[] targets = new String[]{"eee", "ffff"};
        String expected = "eeecd";

        String actual = solution.findReplaceString(s, indices, sources, targets);

        assertEquals(expected, actual);
    }
}
