package leetcode.two_pointers.lc_1616_split_two_strings_to_make_palindrome.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1616_SplitTwoStringsToMakePalindrome}.
 * Problem: Split Two Strings to Make Palindrome - https://leetcode.com/problems/split-two-strings-to-make-palindrome/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1616_SplitTwoStringsToMakePalindromeTest {

    private final Solution1616_SplitTwoStringsToMakePalindrome solution = new Solution1616_SplitTwoStringsToMakePalindrome();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "x", b = "y"
        // Output: true
        String a = "x";
        String b = "y";
        boolean expected = true;

        boolean actual = solution.checkPalindromeFormation(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "xbdef", b = "xecab"
        // Output: false
        String a = "xbdef";
        String b = "xecab";
        boolean expected = false;

        boolean actual = solution.checkPalindromeFormation(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = "ulacfd", b = "jizalu"
        // Output: true
        String a = "ulacfd";
        String b = "jizalu";
        boolean expected = true;

        boolean actual = solution.checkPalindromeFormation(a, b);

        assertEquals(expected, actual);
    }
}
