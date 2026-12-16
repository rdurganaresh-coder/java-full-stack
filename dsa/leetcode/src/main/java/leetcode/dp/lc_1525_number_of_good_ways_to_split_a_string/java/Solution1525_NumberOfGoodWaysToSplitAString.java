package leetcode.dp.lc_1525_number_of_good_ways_to_split_a_string.java;

// Problem: Number of Good Ways to Split a String
// Approach 1/1: Most Simple & Beginner Friendly Java Solution
// Source: https://leetcode.com/problems/number-of-good-ways-to-split-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1525 - Number of Good Ways to Split a String (Medium)
 *
 * You are given a string s.
 *
 * A split is called good if you can split s into two non-empty strings s_left and s_right where their
 * concatenation is equal to s (i.e., s_left + s_right = s) and the number of distinct letters in s_left and
 * s_right is the same.
 *
 * Return the number of good splits you can make in s.
 *
 * Example 1:
 *
 * Input: s = "aacaba"
 * Output: 2
 * Explanation: There are 5 ways to split "aacaba" and 2 of them are good.
 * ("a", "acaba") Left string and right string contains 1 and 3 different letters respectively.
 * ("aa", "caba") Left string and right string contains 1 and 3 different letters respectively.
 * ("aac", "aba") Left string and right string contains 2 and 2 different letters respectively (good split).
 * ("aaca", "ba") Left string and right string contains 2 and 2 different letters respectively (good split).
 * ("aacab", "a") Left string and right string contains 3 and 1 different letters respectively.
 *
 * Example 2:
 *
 * Input: s = "abcd"
 * Output: 1
 * Explanation: Split the string as follows ("ab", "cd").
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only lowercase English letters.
 */
public class Solution1525_NumberOfGoodWaysToSplitAString {
    public int numSplits(String s) {
        int result=0;
        int distint=0;
        int distinct2=0;
        int[] arr=new int[26];
        int[] arr2=new int[26];

        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            if(arr[c]++ == 0) distint++;
        }

        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            if(arr2[c]++ ==0) distinct2++;
            if(arr2[c] == arr[c]) distint--;

            if(distint == distinct2) result++;
        }
        return result;
    }
}
