package leetcode.two_pointers.lc_1876_substrings_of_size_three_with_distinct_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1876_SubstringsOfSizeThreeWithDistinctCharacters}.
 * Problem: Substrings of Size Three with Distinct Characters - https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1876_SubstringsOfSizeThreeWithDistinctCharactersTest {

    private final Solution1876_SubstringsOfSizeThreeWithDistinctCharacters solution = new Solution1876_SubstringsOfSizeThreeWithDistinctCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "xyzzaz"
        // Output: 1
        String s = "xyzzaz";
        int expected = 1;

        int actual = solution.countGoodSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aababcabc"
        // Output: 4
        String s = "aababcabc";
        int expected = 4;

        int actual = solution.countGoodSubstrings(s);

        assertEquals(expected, actual);
    }
}
