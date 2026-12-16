package leetcode.dp.lc_0647_palindromic_substrings.java;

// Problem: Palindromic Substrings
// Approach 1/3: ✔️Beat 100% Users✔️ | 4 Method | TC -O(N) || With Explanation
// Source: https://leetcode.com/problems/palindromic-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #647 - Palindromic Substrings (Medium)
 *
 * Given a string s, return the number of palindromic substrings in it.
 *
 * A string is a palindrome when it reads the same backward as forward.
 *
 * A substring is a contiguous sequence of characters within the string.
 *
 * Example 1:
 *
 * Input: s = "abc"
 * Output: 3
 * Explanation: Three palindromic strings: "a", "b", "c".
 *
 * Example 2:
 *
 * Input: s = "aaa"
 * Output: 6
 * Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists of lowercase English letters.
 */
public class Solution0647_PalindromicSubstrings_Approach1 {
public:
    int count1=0;
 bool isPalindrome(string s, int i, int j) {
    while (i <= j) {
        if (s[i] != s[j]) {
            return false;
            count1++;
        }
        i++;
        j--;
    }
    return true;
}
int countSubstrings(string s) {
    int count = 0;
    for (int i = 0; i < s.length(); i++) {
        for (int j = i; j < s.length(); j++) {
            if (isPalindrome(s, i, j)) {
                count++;
                if(count1==2){
                    break;
                    count1=0;
                }
            }
        }
    }
    return count;
}
};
