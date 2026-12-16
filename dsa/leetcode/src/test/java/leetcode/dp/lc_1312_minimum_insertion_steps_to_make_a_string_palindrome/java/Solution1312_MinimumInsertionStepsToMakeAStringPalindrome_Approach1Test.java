package leetcode.dp.lc_1312_minimum_insertion_steps_to_make_a_string_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1}.
 * Problem: Minimum Insertion Steps to Make a String Palindrome - https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1Test {

    private final Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1 solution = new Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "zzazz"
        // Output: 0
        String s = "zzazz";
        int expected = 0;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "mbadm"
        // Output: 2
        String s = "mbadm";
        int expected = 2;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "leetcode"
        // Output: 5
        String s = "leetcode";
        int expected = 5;

        int actual = solution.minInsertions(s);

        assertEquals(expected, actual);
    }
}
