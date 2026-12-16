package leetcode.strings.lc_3035_maximum_palindromes_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3035_MaximumPalindromesAfterOperations}.
 * Problem: Maximum Palindromes After Operations - https://leetcode.com/problems/maximum-palindromes-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3035_MaximumPalindromesAfterOperationsTest {

    private final Solution3035_MaximumPalindromesAfterOperations solution = new Solution3035_MaximumPalindromesAfterOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abbb","ba","aa"]
        // Output: 3
        String[] words = new String[]{"abbb", "ba", "aa"};
        int expected = 3;

        int actual = solution.maxPalindromesAfterOperations(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abc","ab"]
        // Output: 2
        String[] words = new String[]{"abc", "ab"};
        int expected = 2;

        int actual = solution.maxPalindromesAfterOperations(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["cd","ef","a"]
        // Output: 1
        String[] words = new String[]{"cd", "ef", "a"};
        int expected = 1;

        int actual = solution.maxPalindromesAfterOperations(words);

        assertEquals(expected, actual);
    }
}
