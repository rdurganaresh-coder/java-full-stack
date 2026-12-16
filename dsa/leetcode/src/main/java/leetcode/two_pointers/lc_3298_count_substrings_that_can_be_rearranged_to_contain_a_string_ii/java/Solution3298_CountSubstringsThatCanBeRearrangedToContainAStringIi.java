package leetcode.two_pointers.lc_3298_count_substrings_that_can_be_rearranged_to_contain_a_string_ii.java;

// Problem: Count Substrings That Can Be Rearranged to Contain a String II
// Approach 1/1: Starter Template
// Source: https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3298 - Count Substrings That Can Be Rearranged to Contain a String II (Hard)
 *
 * You are given two strings word1 and word2.
 *
 * A string x is called valid if x can be rearranged to have word2 as a prefix.
 *
 * Return the total number of valid substrings of word1.
 *
 * Note that the memory limits in this problem are smaller than usual, so you must implement a solution with
 * a linear runtime complexity.
 *
 * Example 1:
 *
 * Input: word1 = "bcca", word2 = "abc"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only valid substring is "bcca" which can be rearranged to "abcc" having "abc" as a prefix.
 *
 * Example 2:
 *
 * Input: word1 = "abcabc", word2 = "abc"
 *
 * Output: 10
 *
 * Explanation:
 *
 * All the substrings except substrings of size 1 and size 2 are valid.
 *
 * Example 3:
 *
 * Input: word1 = "abcabc", word2 = "aaabc"
 *
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= word1.length <= 10^6
 *
 * - 1 <= word2.length <= 10^4
 *
 * - word1 and word2 consist only of lowercase English letters.
 */
public class Solution3298_CountSubstringsThatCanBeRearrangedToContainAStringIi {
    public long validSubstringCount(String word1, String word2) {
        
    }
}
