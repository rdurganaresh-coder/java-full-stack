package leetcode.dp.lc_3563_lexicographically_smallest_string_after_adjacent_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2}.
 * Problem: Lexicographically Smallest String After Adjacent Removals - https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2Test {

    private final Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2 solution = new Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: "a"
        String s = "abc";
        String expected = "a";

        String actual = solution.lexicographicallySmallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bcda"
        // Output: ""
        String s = "bcda";
        String expected = "";

        String actual = solution.lexicographicallySmallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zdce"
        // Output: "zdce"
        String s = "zdce";
        String expected = "zdce";

        String actual = solution.lexicographicallySmallestString(s);

        assertEquals(expected, actual);
    }
}
