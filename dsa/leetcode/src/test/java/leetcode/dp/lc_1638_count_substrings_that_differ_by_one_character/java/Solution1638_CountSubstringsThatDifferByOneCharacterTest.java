package leetcode.dp.lc_1638_count_substrings_that_differ_by_one_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1638_CountSubstringsThatDifferByOneCharacter}.
 * Problem: Count Substrings That Differ by One Character - https://leetcode.com/problems/count-substrings-that-differ-by-one-character/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1638_CountSubstringsThatDifferByOneCharacterTest {

    private final Solution1638_CountSubstringsThatDifferByOneCharacter solution = new Solution1638_CountSubstringsThatDifferByOneCharacter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aba", t = "baba"
        // Output: 6
        String s = "aba";
        String t = "baba";
        int expected = 6;

        int actual = solution.countSubstrings(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ab", t = "bb"
        // Output: 3
        String s = "ab";
        String t = "bb";
        int expected = 3;

        int actual = solution.countSubstrings(s, t);

        assertEquals(expected, actual);
    }
}
