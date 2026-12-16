package leetcode.math_bits.lc_1177_can_make_palindrome_from_substring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1177_CanMakePalindromeFromSubstring_Approach2}.
 * Problem: Can Make Palindrome from Substring - https://leetcode.com/problems/can-make-palindrome-from-substring/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1177_CanMakePalindromeFromSubstring_Approach2Test {

    private final Solution1177_CanMakePalindromeFromSubstring_Approach2 solution = new Solution1177_CanMakePalindromeFromSubstring_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcda", queries = [[3,3,0],[1,2,0],[0,3,1],[0,3,2],[0,4,1]]
        // Output: [true,false,false,true,true]
        String s = "abcda";
        int[][] queries = new int[][]{{3, 3, 0}, {1, 2, 0}, {0, 3, 1}, {0, 3, 2}, {0, 4, 1}};
        List<Boolean> expected = List.of(true, false, false, true, true);

        List<Boolean> actual = solution.canMakePaliQueries(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "lyb", queries = [[0,1,0],[2,2,1]]
        // Output: [false,true]
        String s = "lyb";
        int[][] queries = new int[][]{{0, 1, 0}, {2, 2, 1}};
        List<Boolean> expected = List.of(false, true);

        List<Boolean> actual = solution.canMakePaliQueries(s, queries);

        assertEquals(expected, actual);
    }
}
