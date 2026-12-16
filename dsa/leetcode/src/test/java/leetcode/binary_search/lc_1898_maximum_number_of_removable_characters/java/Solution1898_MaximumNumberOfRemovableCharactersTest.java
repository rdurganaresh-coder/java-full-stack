package leetcode.binary_search.lc_1898_maximum_number_of_removable_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1898_MaximumNumberOfRemovableCharacters}.
 * Problem: Maximum Number of Removable Characters - https://leetcode.com/problems/maximum-number-of-removable-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1898_MaximumNumberOfRemovableCharactersTest {

    private final Solution1898_MaximumNumberOfRemovableCharacters solution = new Solution1898_MaximumNumberOfRemovableCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcacb", p = "ab", removable = [3,1,0]
        // Output: 2
        String s = "abcacb";
        String p = "ab";
        int[] removable = new int[]{3, 1, 0};
        int expected = 2;

        int actual = solution.maximumRemovals(s, p, removable);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcbddddd", p = "abcd", removable = [3,2,1,4,5,6]
        // Output: 1
        String s = "abcbddddd";
        String p = "abcd";
        int[] removable = new int[]{3, 2, 1, 4, 5, 6};
        int expected = 1;

        int actual = solution.maximumRemovals(s, p, removable);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcab", p = "abc", removable = [0,1,2,3,4]
        // Output: 0
        String s = "abcab";
        String p = "abc";
        int[] removable = new int[]{0, 1, 2, 3, 4};
        int expected = 0;

        int actual = solution.maximumRemovals(s, p, removable);

        assertEquals(expected, actual);
    }
}
