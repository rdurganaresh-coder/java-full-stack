package leetcode.two_pointers.lc_1961_check_if_string_is_a_prefix_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1961_CheckIfStringIsAPrefixOfArray_Approach1}.
 * Problem: Check If String Is a Prefix of Array - https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1961_CheckIfStringIsAPrefixOfArray_Approach1Test {

    private final Solution1961_CheckIfStringIsAPrefixOfArray_Approach1 solution = new Solution1961_CheckIfStringIsAPrefixOfArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "iloveleetcode", words = ["i","love","leetcode","apples"]
        // Output: true
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        boolean expected = true;

        boolean actual = solution.isPrefixString(s, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "iloveleetcode", words = ["apples","i","love","leetcode"]
        // Output: false
        String s = "iloveleetcode";
        String[] words = new String[]{"apples", "i", "love", "leetcode"};
        boolean expected = false;

        boolean actual = solution.isPrefixString(s, words);

        assertEquals(expected, actual);
    }
}
