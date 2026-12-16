package leetcode.stacks_queues.lc_0316_remove_duplicate_letters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0316_RemoveDuplicateLetters_Approach2}.
 * Problem: Remove Duplicate Letters - https://leetcode.com/problems/remove-duplicate-letters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0316_RemoveDuplicateLetters_Approach2Test {

    private final Solution0316_RemoveDuplicateLetters_Approach2 solution = new Solution0316_RemoveDuplicateLetters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "bcabc"
        // Output: "abc"
        String s = "bcabc";
        String expected = "abc";

        String actual = solution.removeDuplicateLetters(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cbacdcbc"
        // Output: "acdb"
        String s = "cbacdcbc";
        String expected = "acdb";

        String actual = solution.removeDuplicateLetters(s);

        assertEquals(expected, actual);
    }
}
