package leetcode.strings.lc_1704_determine_if_string_halves_are_alike.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1704_DetermineIfStringHalvesAreAlike}.
 * Problem: Determine if String Halves Are Alike - https://leetcode.com/problems/determine-if-string-halves-are-alike/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1704_DetermineIfStringHalvesAreAlikeTest {

    private final Solution1704_DetermineIfStringHalvesAreAlike solution = new Solution1704_DetermineIfStringHalvesAreAlike();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "book"
        // Output: true
        String s = "book";
        boolean expected = true;

        boolean actual = solution.halvesAreAlike(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "textbook"
        // Output: false
        String s = "textbook";
        boolean expected = false;

        boolean actual = solution.halvesAreAlike(s);

        assertEquals(expected, actual);
    }
}
