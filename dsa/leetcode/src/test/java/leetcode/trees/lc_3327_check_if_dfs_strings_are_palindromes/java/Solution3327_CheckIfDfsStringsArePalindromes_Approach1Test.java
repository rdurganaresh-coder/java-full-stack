package leetcode.trees.lc_3327_check_if_dfs_strings_are_palindromes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3327_CheckIfDfsStringsArePalindromes_Approach1}.
 * Problem: Check if DFS Strings Are Palindromes - https://leetcode.com/problems/check-if-dfs-strings-are-palindromes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3327_CheckIfDfsStringsArePalindromes_Approach1Test {

    private final Solution3327_CheckIfDfsStringsArePalindromes_Approach1 solution = new Solution3327_CheckIfDfsStringsArePalindromes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parent = [-1,0,0,1,1,2], s = "aababa"
        // Output: [true,true,false,true,true,true]
        int[] parent = new int[]{-1, 0, 0, 1, 1, 2};
        String s = "aababa";
        boolean[] expected = new boolean[]{true, true, false, true, true, true};

        boolean[] actual = solution.findAnswer(parent, s);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parent = [-1,0,0,0,0], s = "aabcb"
        // Output: [true,true,true,true,true]
        int[] parent = new int[]{-1, 0, 0, 0, 0};
        String s = "aabcb";
        boolean[] expected = new boolean[]{true, true, true, true, true};

        boolean[] actual = solution.findAnswer(parent, s);

        assertArrayEquals(expected, actual);
    }
}
