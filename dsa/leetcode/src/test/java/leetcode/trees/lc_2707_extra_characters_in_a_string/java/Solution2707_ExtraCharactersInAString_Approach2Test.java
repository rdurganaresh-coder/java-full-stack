package leetcode.trees.lc_2707_extra_characters_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2707_ExtraCharactersInAString_Approach2}.
 * Problem: Extra Characters in a String - https://leetcode.com/problems/extra-characters-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2707_ExtraCharactersInAString_Approach2Test {

    private final Solution2707_ExtraCharactersInAString_Approach2 solution = new Solution2707_ExtraCharactersInAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetscode", dictionary = ["leet","code","leetcode"]
        // Output: 1
        String s = "leetscode";
        String[] dictionary = new String[]{"leet", "code", "leetcode"};
        int expected = 1;

        int actual = solution.minExtraChar(s, dictionary);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "sayhelloworld", dictionary = ["hello","world"]
        // Output: 3
        String s = "sayhelloworld";
        String[] dictionary = new String[]{"hello", "world"};
        int expected = 3;

        int actual = solution.minExtraChar(s, dictionary);

        assertEquals(expected, actual);
    }
}
