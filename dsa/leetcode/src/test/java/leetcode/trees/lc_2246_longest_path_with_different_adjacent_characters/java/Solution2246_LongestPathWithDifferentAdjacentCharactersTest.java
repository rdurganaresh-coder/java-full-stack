package leetcode.trees.lc_2246_longest_path_with_different_adjacent_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2246_LongestPathWithDifferentAdjacentCharacters}.
 * Problem: Longest Path With Different Adjacent Characters - https://leetcode.com/problems/longest-path-with-different-adjacent-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2246_LongestPathWithDifferentAdjacentCharactersTest {

    private final Solution2246_LongestPathWithDifferentAdjacentCharacters solution = new Solution2246_LongestPathWithDifferentAdjacentCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parent = [-1,0,0,1,1,2], s = "abacbe"
        // Output: 3
        int[] parent = new int[]{-1, 0, 0, 1, 1, 2};
        String s = "abacbe";
        int expected = 3;

        int actual = solution.longestPath(parent, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parent = [-1,0,0,0], s = "aabc"
        // Output: 3
        int[] parent = new int[]{-1, 0, 0, 0};
        String s = "aabc";
        int expected = 3;

        int actual = solution.longestPath(parent, s);

        assertEquals(expected, actual);
    }
}
