package leetcode.two_pointers.lc_2108_find_first_palindromic_string_in_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2108_FindFirstPalindromicStringInTheArray_Approach1}.
 * Problem: Find First Palindromic String in the Array - https://leetcode.com/problems/find-first-palindromic-string-in-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2108_FindFirstPalindromicStringInTheArray_Approach1Test {

    private final Solution2108_FindFirstPalindromicStringInTheArray_Approach1 solution = new Solution2108_FindFirstPalindromicStringInTheArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abc","car","ada","racecar","cool"]
        // Output: "ada"
        String[] words = new String[]{"abc", "car", "ada", "racecar", "cool"};
        String expected = "ada";

        String actual = solution.firstPalindrome(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["notapalindrome","racecar"]
        // Output: "racecar"
        String[] words = new String[]{"notapalindrome", "racecar"};
        String expected = "racecar";

        String actual = solution.firstPalindrome(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["def","ghi"]
        // Output: ""
        String[] words = new String[]{"def", "ghi"};
        String expected = "";

        String actual = solution.firstPalindrome(words);

        assertEquals(expected, actual);
    }
}
