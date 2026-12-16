package leetcode.trees.lc_2193_minimum_number_of_moves_to_make_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2193_MinimumNumberOfMovesToMakePalindrome}.
 * Problem: Minimum Number of Moves to Make Palindrome - https://leetcode.com/problems/minimum-number-of-moves-to-make-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2193_MinimumNumberOfMovesToMakePalindromeTest {

    private final Solution2193_MinimumNumberOfMovesToMakePalindrome solution = new Solution2193_MinimumNumberOfMovesToMakePalindrome();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aabb"
        // Output: 2
        String s = "aabb";
        int expected = 2;

        int actual = solution.minMovesToMakePalindrome(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "letelt"
        // Output: 2
        String s = "letelt";
        int expected = 2;

        int actual = solution.minMovesToMakePalindrome(s);

        assertEquals(expected, actual);
    }
}
