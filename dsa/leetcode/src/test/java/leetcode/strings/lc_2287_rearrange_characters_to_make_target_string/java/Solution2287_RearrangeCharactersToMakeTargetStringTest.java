package leetcode.strings.lc_2287_rearrange_characters_to_make_target_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2287_RearrangeCharactersToMakeTargetString}.
 * Problem: Rearrange Characters to Make Target String - https://leetcode.com/problems/rearrange-characters-to-make-target-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2287_RearrangeCharactersToMakeTargetStringTest {

    private final Solution2287_RearrangeCharactersToMakeTargetString solution = new Solution2287_RearrangeCharactersToMakeTargetString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ilovecodingonleetcode", target = "code"
        // Output: 2
        String s = "ilovecodingonleetcode";
        String target = "code";
        int expected = 2;

        int actual = solution.rearrangeCharacters(s, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcba", target = "abc"
        // Output: 1
        String s = "abcba";
        String target = "abc";
        int expected = 1;

        int actual = solution.rearrangeCharacters(s, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abbaccaddaeea", target = "aaaaa"
        // Output: 1
        String s = "abbaccaddaeea";
        String target = "aaaaa";
        int expected = 1;

        int actual = solution.rearrangeCharacters(s, target);

        assertEquals(expected, actual);
    }
}
