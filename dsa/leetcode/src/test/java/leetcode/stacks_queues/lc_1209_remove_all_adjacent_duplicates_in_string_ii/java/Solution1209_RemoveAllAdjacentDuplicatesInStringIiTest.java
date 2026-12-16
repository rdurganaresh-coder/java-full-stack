package leetcode.stacks_queues.lc_1209_remove_all_adjacent_duplicates_in_string_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1209_RemoveAllAdjacentDuplicatesInStringIi}.
 * Problem: Remove All Adjacent Duplicates in String II - https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1209_RemoveAllAdjacentDuplicatesInStringIiTest {

    private final Solution1209_RemoveAllAdjacentDuplicatesInStringIi solution = new Solution1209_RemoveAllAdjacentDuplicatesInStringIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", k = 2
        // Output: "abcd"
        String s = "abcd";
        int k = 2;
        String expected = "abcd";

        String actual = solution.removeDuplicates(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "deeedbbcccbdaa", k = 3
        // Output: "aa"
        String s = "deeedbbcccbdaa";
        int k = 3;
        String expected = "aa";

        String actual = solution.removeDuplicates(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "pbbcggttciiippooaais", k = 2
        // Output: "ps"
        String s = "pbbcggttciiippooaais";
        int k = 2;
        String expected = "ps";

        String actual = solution.removeDuplicates(s, k);

        assertEquals(expected, actual);
    }
}
