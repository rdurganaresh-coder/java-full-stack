package leetcode.trees.lc_2791_count_paths_that_can_form_a_palindrome_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1}.
 * Problem: Count Paths That Can Form a Palindrome in a Tree - https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1Test {

    private final Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1 solution = new Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parent = [-1,0,0,1,1,2], s = "acaabc"
        // Output: 8
        List<Integer> parent = new ArrayList<>(List.of(-1, 0, 0, 1, 1, 2));
        String s = "acaabc";
        long expected = 8L;

        long actual = solution.countPalindromePaths(parent, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parent = [-1,0,0,0,0], s = "aaaaa"
        // Output: 10
        List<Integer> parent = new ArrayList<>(List.of(-1, 0, 0, 0, 0));
        String s = "aaaaa";
        long expected = 10L;

        long actual = solution.countPalindromePaths(parent, s);

        assertEquals(expected, actual);
    }
}
