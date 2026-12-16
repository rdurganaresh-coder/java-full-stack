package leetcode.dp.lc_0131_palindrome_partitioning.java;

// Problem: Palindrome Partitioning
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/palindrome-partitioning/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #131 - Palindrome Partitioning (Medium)
 *
 * Given a string s, partition s such that every substring of the partition is a palindrome. Return all
 * possible palindrome partitioning of s.
 *
 * Example 1:
 *
 * Input: s = "aab"
 * Output: [["a","a","b"],["aa","b"]]
 *
 * Example 2:
 *
 * Input: s = "a"
 * Output: [["a"]]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 16
 *
 * - s contains only lowercase English letters.
 */
public class Solution0131_PalindromePartitioning {

    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<List<String>>();
        if (s.equals("")) {
            res.add(new ArrayList<String>());
            return res;
        }
        for (int i = 0; i < s.length(); i++) {
            if (isPalindrome(s, i + 1)) {
                for (List<String> list : partition(s.substring(i + 1))) {
                    list.add(0, s.substring(0, i + 1));
                    res.add(list);
                }
            }
        }
        return res;
    }

    public boolean isPalindrome(String s, int n) {
        for (int i = 0; i < n / 2; i++) {
            if (s.charAt(i) != s.charAt(n - i - 1)) return false;
        }
        return true;
    }
}
