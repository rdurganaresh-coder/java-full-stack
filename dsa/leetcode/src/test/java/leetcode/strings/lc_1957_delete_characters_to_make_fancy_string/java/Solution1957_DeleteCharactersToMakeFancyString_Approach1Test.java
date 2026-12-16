package leetcode.strings.lc_1957_delete_characters_to_make_fancy_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1957_DeleteCharactersToMakeFancyString_Approach1}.
 * Problem: Delete Characters to Make Fancy String - https://leetcode.com/problems/delete-characters-to-make-fancy-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1957_DeleteCharactersToMakeFancyString_Approach1Test {

    private final Solution1957_DeleteCharactersToMakeFancyString_Approach1 solution = new Solution1957_DeleteCharactersToMakeFancyString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leeetcode"
        // Output: "leetcode"
        String s = "leeetcode";
        String expected = "leetcode";

        String actual = solution.makeFancyString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaabaaaa"
        // Output: "aabaa"
        String s = "aaabaaaa";
        String expected = "aabaa";

        String actual = solution.makeFancyString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aab"
        // Output: "aab"
        String s = "aab";
        String expected = "aab";

        String actual = solution.makeFancyString(s);

        assertEquals(expected, actual);
    }
}
