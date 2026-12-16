package leetcode.stacks_queues.lc_1047_remove_all_adjacent_duplicates_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1047_RemoveAllAdjacentDuplicatesInString}.
 * Problem: Remove All Adjacent Duplicates In String - https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1047_RemoveAllAdjacentDuplicatesInStringTest {

    private final Solution1047_RemoveAllAdjacentDuplicatesInString solution = new Solution1047_RemoveAllAdjacentDuplicatesInString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abbaca"
        // Output: "ca"
        String s = "abbaca";
        String expected = "ca";

        String actual = solution.removeDuplicates(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "azxxzy"
        // Output: "ay"
        String s = "azxxzy";
        String expected = "ay";

        String actual = solution.removeDuplicates(s);

        assertEquals(expected, actual);
    }
}
