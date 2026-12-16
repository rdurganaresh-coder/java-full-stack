package leetcode.dp.lc_2957_remove_adjacent_almost_equal_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2957_RemoveAdjacentAlmostEqualCharacters}.
 * Problem: Remove Adjacent Almost-Equal Characters - https://leetcode.com/problems/remove-adjacent-almost-equal-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2957_RemoveAdjacentAlmostEqualCharactersTest {

    private final Solution2957_RemoveAdjacentAlmostEqualCharacters solution = new Solution2957_RemoveAdjacentAlmostEqualCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "aaaaa"
        // Output: 2
        String word = "aaaaa";
        int expected = 2;

        int actual = solution.removeAlmostEqualCharacters(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "abddez"
        // Output: 2
        String word = "abddez";
        int expected = 2;

        int actual = solution.removeAlmostEqualCharacters(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "zyxyxyz"
        // Output: 3
        String word = "zyxyxyz";
        int expected = 3;

        int actual = solution.removeAlmostEqualCharacters(word);

        assertEquals(expected, actual);
    }
}
