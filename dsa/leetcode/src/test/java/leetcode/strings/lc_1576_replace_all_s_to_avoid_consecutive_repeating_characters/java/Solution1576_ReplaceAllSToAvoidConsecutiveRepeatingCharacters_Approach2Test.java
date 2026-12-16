package leetcode.strings.lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2}.
 * Problem: Replace All ?'s to Avoid Consecutive Repeating Characters - https://leetcode.com/problems/replace-all-s-to-avoid-consecutive-repeating-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2Test {

    private final Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2 solution = new Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "?zs"
        // Output: "azs"
        String s = "?zs";
        String expected = "azs";

        String actual = solution.modifyString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ubv?w"
        // Output: "ubvaw"
        String s = "ubv?w";
        String expected = "ubvaw";

        String actual = solution.modifyString(s);

        assertEquals(expected, actual);
    }
}
